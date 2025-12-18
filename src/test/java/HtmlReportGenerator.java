import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class HtmlReportGenerator {
    public static void generateReport(List<TestResult> results, String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("<!DOCTYPE html><html><head><title>Test Report</title><style>");
            writer.write("table { border-collapse: collapse; width: 100%; }");
            writer.write("th, td { padding: 8px; text-align: left; border: 1px solid #ddd; }");
            writer.write("tr:hover { background-color: #f5f5f5; }");
            writer.write("</style></head><body>");
            writer.write("<h1>Test Results</h1>");
            writer.write("<table>");
            writer.newLine();
            writer.write("    <tr>");
            writer.newLine();
            writer.write("        <th>Test</th>");
            writer.newLine();
            writer.write("        <th>Status</th>");
            writer.newLine();
            writer.write("        <th>Duration (ms)</th>");
            writer.newLine();
            writer.write("        <th>Error</th>");
            writer.newLine();
            writer.write("        <th>Screenshot</th>");
            writer.newLine();
            writer.write("    </tr>");

            // Строки таблицы с отступами
            for (TestResult result : results) {
                writer.newLine();
                writer.write("    <tr>");
                writer.newLine();
                writer.write("        <td>" + result.name + "</td>");
                writer.newLine();
                writer.write("        <td style='color: " + (result.status.equals("Passed") ? "green" : "red") + ";'>" +
                        result.status + "</td>");
                writer.newLine();
                writer.write("        <td>" + result.duration + "</td>");
                writer.newLine();
                writer.write("        <td>" + (result.error != null ? result.error : "-") + "</td>");
                writer.newLine();
                writer.write("        <td>" + (result.screenshot != null ?
                        "<a href='" + result.screenshot + "'>View</a>" : "-") + "</td>");
                writer.newLine();
                writer.write("    </tr>");
            }

            writer.newLine();
            writer.write("</table></body></html>");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}