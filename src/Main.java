import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        for (int i = 1; i <= 10; i++) {
            String inFile = "tests/test" + i + "_in.md";
            String outFile = "tests/test" + i + "_out.html";
            List<String> lines = readLines(inFile);
            String html = convertAllLines(lines);
            writeHtml(outFile, html);
        }
        System.out.println("Done");
    }

    public static List<String> readLines(String fileName) throws IOException {
        return Files.readAllLines(Path.of(fileName));
    }

    public static void writeHtml(String fileName, String content) throws IOException {
        Files.writeString(Path.of(fileName), content);
    }

    public static String convertAllLines(List<String> lines) {
        String html = "<html><body>\n";

        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            if (line.startsWith("#")) {
                html += convertHeading(line) + "\n";
            } else if (line.startsWith("- ")) {
                html += convertListItem(line) + "\n";
            } else if (line.startsWith("> ")) {
                html += convertQuote(line) + "\n";
            } else if (line.equals("---")) {
                html += "<hr>\n";
            } else {
                html += convertParagraph(line) + "\n";
            }
        }

        html += "</body></html>";
        return html;
    }

    public static String convertHeading(String line) {
        int level = 0;
        while (level < line.length() && line.charAt(level) == '#') {
            level++;
        }
        String text = line.substring(level).trim();
        text = formatInline(text);
        return "<h" + level + ">" + text + "</h" + level + ">";
    }

    public static String convertListItem(String line) {
        String text = line.substring(2).trim();
        return "<li>" + formatInline(text) + "</li>";
    }

    public static String convertQuote(String line) {
        String text = line.substring(2).trim();
        return "<blockquote>" + formatInline(text) + "</blockquote>";
    }

    public static String convertParagraph(String line) {
        return "<p>" + formatInline(line) + "</p>";
    }

    public static String formatInline(String text) {
        text = escapeHtml(text);
        text = replacePair(text, "**", "<strong>", "</strong>");
        text = replacePair(text, "*", "<em>", "</em>");
        text = replacePair(text, "`", "<code>", "</code>");
        return text;
    }

    public static String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    public static String replacePair(String text, String marker, String openTag, String closeTag) {
        int start = text.indexOf(marker);
        while (start != -1) {
            int end = text.indexOf(marker, start + marker.length());
            if (end == -1) {
                break;
            }
            String before = text.substring(0, start);
            String middle = text.substring(start + marker.length(), end);
            String after = text.substring(end + marker.length());

            text = before + openTag + middle + closeTag + after;
            start = text.indexOf(marker);
        }
        return text;
    }
}