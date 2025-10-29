# 📰 XNews  
A lightweight **Java + Gradle** application for fetching, parsing, and displaying news articles from external APIs.

---

## 📘 Overview  
**XNews** is a modular Java application that interacts with a public News API to fetch and display real-time articles.  
It demonstrates **clean code architecture**, **JSON parsing**, and **Gradle-based automation** — making it an ideal reference for building API-driven Java projects.

---

## 🚀 Features  
- ✅ Fetch latest news from configurable API endpoints  
- ✅ Parse and map JSON data to Java objects  
- ✅ Manage user preferences (category, language, etc.)  
- ✅ CLI-based lightweight interface  
- ✅ Easy configuration via environment variables or properties file  
- ✅ Modular and extensible design  

---

## 🧩 Architecture  

```

App.java ─────► NewsApiClient.java ──► (API JSON)
│                          │
▼                          ▼
UserPreference.java       NewsApiResponse.java
│                          │
▼                          ▼
NewsParser.java ─► NewsArticle.java

````

### **Class Responsibilities**

| Class | Description |
|--------|-------------|
| `App.java` | Main entry point of the application. Reads configuration, initializes client, fetches news, and displays results. |
| `NewsApiClient.java` | Handles HTTP requests to the News API and retrieves JSON responses. |
| `NewsApiResponse.java` | Data model representing the raw structure of the API response. |
| `NewsArticle.java` | Represents a single news article with title, description, source, URL, and timestamp. |
| `NewsParser.java` | Converts `NewsApiResponse` into a list of `NewsArticle` objects. |
| `UserPreference.java` | Stores user settings such as category, language, and source preferences. |

---

## ⚙️ Prerequisites  

Make sure you have:
- **Java 11** or higher  
- **Gradle Wrapper** (included in the project)  
- **Internet connection** (for API requests)  
-  API key for your News API provider  

---

## 🛠️ Project Setup  

### 1️⃣ Clone the repository  
```bash
git clone https://github.com/KaizenGirl1111/XNews.git
cd XNews
````

### 2️⃣ Build the project

```bash
./gradlew clean build
```

*(On Windows, use `gradlew.bat` instead of `./gradlew`)*

### 3️⃣ Run the project

```bash
./gradlew run
```

---

## ▶️ Running the Application

Run directly from Gradle with arguments:

```bash
./gradlew run --args="--category=technology --limit=5"
```

### Example Output

```
Fetching news for category: technology
---------------------------------------
1. Google unveils new AI tools for developers
   Source: TechCrunch
   URL: https://techcrunch.com/article
   Published: 2025-10-28T09:30:00Z
---------------------------------------
2. Meta announces VR breakthroughs...
```

---

## 🧱 Project Structure

```
XNews/
│
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── run.sh
├── .gitignore
│
└── src/
    ├── main/java/com/crio/xnews/
    │   ├── App.java
    │   ├── NewsApiClient.java
    │   ├── NewsApiResponse.java
    │   ├── NewsArticle.java
    │   ├── NewsParser.java
    │   └── UserPreference.java
    │
    |── resources
        ├── users.json
    └── test/java/com/crio/xnews/
        └── (unit tests)
   
```

---

## 🧪 Testing

Run all tests:

```bash
./gradlew test
```

### Suggested Tests

* ✅ `NewsParserTest` — Validate JSON parsing logic
* ✅ `NewsApiClientTest` — Mock HTTP responses and error handling
* ✅ `UserPreferenceTest` — Verify preference management

---

## 📦 To test locally:

```bash
./gradlew publishToMavenLocal
```

---

## 💡 Future Enhancements

* Add caching of API responses
* Include offline mode
* Support multiple APIs
* Add retry/backoff logic for failed requests
* Build a lightweight GUI (JavaFX / Swing)

---

## 🤝 Contributing

Contributions are welcome!

1. **Fork** the repository
2. **Create** a new branch

   ```bash
   git checkout -b feature/your-feature
   ```
3. **Commit** your changes

   ```bash
   git commit -m "Added feature X"
   ```
4. **Push** to your branch

   ```bash
   git push origin feature/your-feature
   ```
5. **Open a Pull Request** on GitHub

---

## 📜 License

This project is licensed under the **Apache License 2.0**.
See the [LICENSE](LICENSE) file for details.

---

## 👩‍💻 Maintainer

**Author:** Avni Uplabdhee
**GitHub:** [KaizenGirl1111](https://github.com/KaizenGirl1111)
**Project:** [XNews](https://github.com/KaizenGirl1111/XNews)

---

