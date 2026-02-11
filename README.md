# Assignment 1 - Servlet Basics

## Overview
This project demonstrates a basic Jakarta EE servlet that displays dynamic content and handles request parameters safely.

## Running the Application
URL: `http://localhost:8080/assignment_1/Assignment1?name=YourName`

## Screenshots
- Browser: `images/assignment1-browser.png`
- Payara Admin Console: `images/assignment1-payara-applications.png`

## Depth & Professionalism

### Thread Safety Note
Servlets are multi-threaded by design - the servlet container creates a single instance of each servlet and reuses it to handle multiple concurrent requests. This means multiple threads can execute `doGet()` simultaneously. Instance variables would be shared across all requests, creating race conditions. In this assignment, I avoided instance fields entirely, using only local variables within `doGet()`, which are thread-safe because each thread gets its own stack frame.

### Security Note (XSS)
Raw user input must never be printed directly into HTML because it can contain malicious code. For example, if a user provides `name=<script>alert('XSS')</script>`, the browser would execute this JavaScript, potentially stealing cookies or performing actions on behalf of the user. The `escapeHtml()` method converts special HTML characters (`<`, `>`, `&`, `"`, `'`) into their HTML entity equivalents (`&lt;`, `&gt;`, etc.), ensuring the browser displays them as text rather than interpreting them as code. This prevents Cross-Site Scripting (XSS) attacks.
