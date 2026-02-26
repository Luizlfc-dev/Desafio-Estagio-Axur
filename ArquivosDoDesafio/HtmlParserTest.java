import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HtmlParserTest {

    @Test
    void testFindDeepestText_withSingleLevel() {
        HtmlParser parser = new HtmlParser();
        List<String> htmlLines = Arrays.asList(
                "<html>",
                "Level 1 text",
                "</html>"
        );

        String result = parser.findDeepestText(htmlLines);

        assertEquals("Level 1 text", result);
    }
    @Test
    void testFindDeepestText_withMultipleLevels() {
        HtmlParser parser = new HtmlParser();
        List<String> htmlLines = Arrays.asList(
                "<html>",
                "<head>",
                "<title>",
                "Deepest Text",
                "</title>",
                "</head>",
                "<body>",
                "Body text",
                "</body>",
                "</html>"
        );

        String result = parser.findDeepestText(htmlLines);

        assertEquals("Deepest Text", result);
    }
    @Test
    void testMalformedHtml_withUnmatchedTags() {
        HtmlParser parser = new HtmlParser();
        List<String> htmlLines = Arrays.asList(
                "<html>",
                "<div>",
                "Conteudo",
                "</span>",
                "</html>"
        );

        assertEquals("malformed HTML", parser.findDeepestText(htmlLines));
    }
}