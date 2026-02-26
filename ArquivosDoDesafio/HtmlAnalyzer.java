import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class HtmlAnalyzer {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("URL connection error");
            return;
        }

        String url = args[0];
        HtmlService service = new HtmlService();
        HtmlParser parser = new HtmlParser();

        try {

            List<String> htmlLines = service.fetchHtmlLines(url);
            String result = parser.findDeepestText(htmlLines);
            System.out.println(result);

        } catch (Exception e) {

            System.out.println("URL connection error");

        }
    }
}

class HtmlParser {

    public String findDeepestText(List<String> lines) {
        Stack<String> tagStack = new Stack<>();
        String deepestText = "";
        int maxDepth = -1;

        for (String line : lines) {
            String trimmedLine = line.trim();

            if (isOpeningTag(trimmedLine)) {
                tagStack.push(extractTagName(trimmedLine));
            }
            else if (isClosingTag(trimmedLine)) {
                if (isStackInvalidForClosingTag(tagStack, trimmedLine)) {
                    return "malformed HTML";
                }
                tagStack.pop();
            }
            else {

                int currentDepth = tagStack.size();
                if (currentDepth > maxDepth) {
                    maxDepth = currentDepth;
                    deepestText = trimmedLine;
                }
            }
        }

        return (tagStack.isEmpty() && maxDepth != -1) ? deepestText : "malformed HTML";
    }

    private boolean isOpeningTag(String line) {
        return line.startsWith("<") && !line.startsWith("</") && line.endsWith(">");
    }

    private boolean isClosingTag(String line) {
        return line.startsWith("</") && line.endsWith(">");
    }

    private String extractTagName(String tag) {
        return tag.replace("<", "").replace(">", "").replace("/", "").trim();
    }

    private boolean isStackInvalidForClosingTag(Stack<String> stack, String closingTag) {
        if (stack.isEmpty()) return true;

        String lastOpenedTag = stack.peek();
        String currentClosingTag = extractTagName(closingTag);

        return !lastOpenedTag.equals(currentClosingTag);
    }
}

class HtmlService {

    public List<String> fetchHtmlLines(String urlString) throws IOException, URISyntaxException {
        List<String> lines = new ArrayList<>();
        URL url = new URI(urlString).toURL();
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    lines.add(line);
                }
            }
        } finally {
            connection.disconnect();
        }

        return lines;
    }
}