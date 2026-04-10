# 🤖 Android LLM UI App

An Android application that allows users to interact with Large Language Models (LLMs) via a simple UI.  
Users can enter prompts and receive AI-generated responses in real time.

---

## 🚀 Features

- 📱 Clean Android UI
- 🧠 Supports LLM APIs (Groq / OpenAI / Anthropic toggle)
- ✍️ User prompt input
- ⚡ Real-time response display
- 🎨 Custom styled UI matching assignment requirements
- 🔐 Secure API key handling (recommended)

---

## 🛠️ Tech Stack

- Language: Java  
- Platform: Android (XML UI)  
- Networking: HttpURLConnection  
- LLM Provider: Groq API (default)

---

## 📂 Project Structure

app/
 ├── src/main/java/net/learn2develop/Services/
 │    └── MainActivity.java
 ├── src/main/res/layout/
 │    └── activity_main.xml
 ├── src/main/res/values/
 │    └── colors.xml, strings.xml

---

## ⚙️ Setup Instructions

### 1. Clone the repository

git clone https://github.com/jayavyas0701/android-llm-ui-app.git  
cd android-llm-ui-app  

---

### 2. Open in Android Studio

- Open Android Studio  
- Click "Open Project"  
- Select the project folder  

---

### 3. Add your API Key

⚠️ Do NOT hardcode your API key in production  

For testing, update in MainActivity.java:

private static final String API_KEY = "YOUR_API_KEY_HERE";

👉 Recommended:
- Use local.properties  
- Or environment variables  

---

### 4. Run the App

- Connect emulator or physical device  
- Click Run ▶️  

---

## 📸 App UI

- Select provider (Anthropic / OpenAI)  
- Enter prompt  
- Tap Send  
- View response in scrollable output area  

---

## ⚠️ Known Issues

- Large responses may need scrolling  
- API rate limits may apply  
- Free-tier APIs may have quota limits  

---

## 🔐 Security Note

- Never commit API keys to GitHub  
- Use .gitignore for sensitive files  
- Rotate keys if exposed  

---

## 📌 Future Improvements

- Streaming responses  
- Voice input  
- Chat history  
- Better error handling UI  
- Dark mode  

---

## 👨‍💻 Author

Jaya Jha  

---

## 📄 License

This project is for academic/demo purposes.
