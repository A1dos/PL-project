# Markdown-to-HTML Converter

Java console application that converts Markdown files into HTML using modular methods and 10 test cases.

- **Video:** https://youtu.be/cuTyi1wc6cU
- **Presentation:** https://docs.google.com/presentation/d/1ax5bESaOHzLq2CjW6DSWGMypF7ys4T1w/edit?usp=drive_link&ouid=107603536824141853958&rtpof=true&sd=true

## Overview & Algorithms
- **Design:** Split into file I/O (`readLines`, `writeHtml`), block parsing (`convertAllLines`, `convertHeading`, `convertListItem`, `convertQuote`, `<hr>`, `convertParagraph`), and inline formatting (`formatInline`, `escapeHtml`, `replacePair`).
- **Algorithms & Data Structures:** Line-by-line processing with `List<String>` and string slicing; `escapeHtml` escapes `&` before `<` and `>` to prevent double-escaping; `replacePair` breaks cleanly when a closing marker is missing.
- **Challenges & Improvements:** Handled unclosed markers and empty files safely; future improvements include wrapping `<li>` items in `<ul>` tags and supporting multi-line code blocks.

## Tests
10 test pairs (`test1`–`test10`) in `tests/` covering standard Markdown elements, empty input, unclosed markers, and special characters.
