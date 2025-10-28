
# 🔗 Broken Links Checker — Java Streams Implementation

## 🌐 Overview
This project demonstrates how to **detect broken links** on a webpage using **Selenium WebDriver** in Java.  
It showcases the power of **Java Streams API** — both **Sequential** and **Parallel Streams** — to measure performance and optimize link validation tasks.

---

## ⚙️ Features
✅ Automates browser navigation using **Selenium + ChromeDriver**  
✅ Extracts all hyperlink URLs (`<a>` tags) from a webpage  
✅ Validates each URL via `HttpURLConnection`  
✅ Supports both:
- 🧵 **Sequential Stream** — checks one link at a time  
- ⚡ **Parallel Stream** — checks multiple links concurrently (multi-threaded)  
✅ Displays total execution time and performance gain  

---

## 🧠 Concepts Covered
| 🧩 Concept | 📘 Description |
|------------|----------------|
| **Streams API** | Simplifies collection processing in Java 8+ |
| **Sequential Stream** | Executes tasks one after another |
| **Parallel Stream** | Splits tasks across multiple threads (ForkJoinPool) |
| **Performance Optimization** | Demonstrates multi-threaded advantage |
| **Broken Link Handling** | Uses HTTP response codes to detect broken URLs |

---

## 🚀 How It Works
1. 🌍 Launches **Chrome browser** using Selenium.  
2. 📥 Opens a target website (e.g., [naukri.com](https://www.naukri.com)).  
3. 🔗 Extracts all hyperlinks from the page.  
4. 🧪 Validates each link using `HttpURLConnection`:  
   - ✅ `ResponseCode < 400`: Valid link  
   - ❌ `ResponseCode >= 400`: Broken link  
5. 🧭 Compares **execution time** for sequential and parallel processing.  
6. 🧾 Prints a clear **performance summary**.

---

## 🏆 Performance Comparison

| ⚙️ Method | ⏱️ Execution Time | 🚀 Performance Gain |
|:----------|:----------------:|:-------------------:|
| **Sequential Stream** | 71.937 seconds | Baseline |
| **Parallel Stream** | 11.35 seconds | ⚡ **6.3x Faster** |

💡 *The `parallelStream()` version leverages multiple CPU cores, dramatically reducing total time while maintaining accuracy.*

---

## 📂 Project Structure
```
JavaStreams/
├── src/test/java/
│   └── brokenlinks/
│       ├── BrokenLinks.java          # Common setup & link extraction
│       ├── sequentialStream.java     # Sequential stream implementation
│       └── parallelStream.java       # Parallel stream implementation
├── pom.xml                           # Maven dependencies (Selenium, WebDriverManager)
└── README.md                         # Project documentation
```

---

## 🧪 Example Console Output
```
Total URLs to check: 210
Checking links with Parallel Stream...

✅ Checked: 210 | Broken: 7 | Valid: 198 | Exceptions: 5 | Time: 11.35s

========================================
Performance Comparison:
Sequential: 71.937 seconds
Parallel: 11.35 seconds
Speedup: 6.3x
========================================

Closing browser...
Browser closed successfully!
```

---

## 🧰 Dependencies
Make sure your `pom.xml` includes:
```xml
<dependencies>
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.25.0</version>
    </dependency>
    <dependency>
        <groupId>io.github.bonigarcia</groupId>
        <artifactId>webdrivermanager</artifactId>
        <version>5.9.2</version>
    </dependency>
</dependencies>
```

---

## 🧾 Summary
| 💡 Aspect | 🧵 Sequential Stream | ⚡ Parallel Stream |
|------------|----------------------|--------------------|
| **Execution Type** | Single Thread | Multi-Thread |
| **Speed** | Slow | Much Faster |
| **Ease of Use** | Simple | Simple with `.parallelStream()` |
| **Ideal For** | Small datasets | Large number of links |

---

## 🌟 Key Takeaway
> ⚡ Using **Parallel Streams** in Java can **boost performance by 5x–7x** in I/O-bound tasks like link validation — without changing your core logic.

---

👨‍💻 **Author:** *Saran Kumar*  

