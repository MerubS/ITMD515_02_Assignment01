package io.github.merubs.assignment_1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/Assignment1")
public class Assignment1Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response content type
        response.setContentType("text/html");

        // Get the name parameter safely
        String nameParam = request.getParameter("name");
        String safeName = escapeHtml(nameParam == null ? "" : nameParam.trim());
        if (safeName.isBlank()) {
            safeName = "(name not provided)";
        }

        // Get current date/time
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String currentDateTime = now.format(formatter);

        // Write HTML response
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("    <title>Assignment 1</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <h1>Assignment 1 Servlet</h1>");
        out.println("    <p><strong>Student Name:</strong> " + safeName + "</p>");
        out.println("    <p><strong>Current Date/Time:</strong> " + currentDateTime + "</p>");
        out.println("    <p><em>Refresh the page to see the time update.</em></p>");
        out.println("</body>");
        out.println("</html>");
    }

    // Escapes characters that have special meaning in HTML.
    // This prevents injected HTML/script from being interpreted by the browser.
    private static String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}