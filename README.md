[README.md](https://github.com/user-attachments/files/35544111/README.md)
# Selenium Java Broken Link Checker

A simple Selenium WebDriver + Java utility that scans a webpage's anchor links and checks their HTTP response status codes to identify broken links.

## Features
- Opens the target page using Chrome and Selenium.
- Collects anchor (`<a>`) links and de-duplicates URLs.
- Checks links using HTTP `HEAD` requests.
- Retries with `GET` when a server does not support `HEAD` (405/501).
- Prints `VALID`, `BROKEN`, `ERROR`, or `SKIPPED` with useful details.
- Closes the browser even if an error occurs.

## Tech Stack
- Java 17
- Selenium WebDriver 4.27.0
- Maven
- Chrome
- Java `HttpURLConnection`

## Prerequisites
- JDK 17 installed
- Maven installed (or Maven support in your IDE)
- Google Chrome installed

Selenium Manager (included with Selenium) can help resolve the compatible ChromeDriver automatically.

## Run
1. Clone this repository.
2. Open it in IntelliJ IDEA or Eclipse as a Maven project.
3. Allow Maven to download dependencies.
4. Run `src/main/java/BrokenLinkChecker.java`.


## Target website
The starter test checks `https://www.trajectormedical.com/`. Change the `WEBSITE_URL` constant to scan another site.


## How it works
1. Selenium opens the target website.
2. The program finds all `<a>` elements and extracts `href` attributes.
3. URLs are de-duplicated with a `LinkedHashSet`.
4. Non-HTTP links (for example `mailto:`, `tel:`, JavaScript, and fragment links) are skipped.
5. Each web URL is checked using an HTTP request. Status codes 400 or above are reported as `BROKEN`; lower status codes are reported as `VALID`.
6. Network/request exceptions are reported as `ERROR` and should be reviewed—an error is not always proof the link is broken.

## Example output
```text
Total unique links found: 25
VALID: https://www.example.com | Status: 200
BROKEN: https://www.example.com/not-found | Status: 404
SKIPPED: mailto:contact@example.com
ERROR: https://example.org | Connection timed out
```

## Author
Anjali Saini | QA Automation Engineer
