# Smart Email Reply Assistant

An AI-powered Chrome Extension that integrates directly into Gmail and generates intelligent email replies using Google's Gemini API. The project combines a Spring Boot backend with a lightweight React frontend to provide context-aware responses in different tones without leaving Gmail.

## Features

- 🤖 AI-generated email replies using Gemini API
- 📧 Direct integration with Gmail via Chrome Extension
- 🎭 Generate replies in multiple tones
  - Professional
  - Friendly
  - Formal
  - Casual
- ⚡ Fast REST API built with Spring Boot
- 🎨 Lightweight React (Vite) frontend
- 🔒 Secure backend architecture with API key protection

## Tech Stack

### Frontend
- React
- Vite
- JavaScript
- HTML
- CSS

### Backend
- Spring Boot
- Java
- Maven
- Spring Web
- WebClient

### AI
- Google Gemini API

### Browser Extension
- Chrome Extension (Manifest V3)

## Project Architecture

```
Chrome Extension
        │
        ▼
 React Frontend
        │
        ▼
Spring Boot REST API
        │
        ▼
 Google Gemini API
```

## Folder Structure

```
Email-Reply-Assistant
│
├── email-writer-sb/          # Spring Boot Backend
│
├── email-writer-react/       # React Frontend
│
└── email-writer-ext/         # Chrome Extension
```

## How It Works

1. Open Gmail.
2. Select an email you want to reply to.
3. Click the **AI Reply** button injected by the extension.
4. Choose the desired response tone.
5. The extension sends the email content to the Spring Boot backend.
6. The backend calls the Gemini API.
7. The generated reply is returned and inserted into Gmail's reply box.

## Installation

### 1. Clone the Repository

```bash
git clone https://github.com/<your-username>/Email-Reply-Assistant.git
cd Email-Reply-Assistant
```

---

### 2. Backend Setup

Navigate to the backend project.

```bash
cd email-writer-sb
```

Add your Gemini API key in:

```
application.properties
```

Example:

```properties
gemini.api.url=YOUR_GEMINI_API_URL
gemini.api.key=YOUR_API_KEY
```

Run the application:

```bash
mvn spring-boot:run
```

The backend starts on:

```
http://localhost:8080
```

---

### 3. Frontend Setup

```bash
cd email-writer-react
npm install
npm run dev
```

---

### 4. Load Chrome Extension

1. Open Chrome.
2. Navigate to `chrome://extensions`.
3. Enable **Developer Mode**.
4. Click **Load unpacked**.
5. Select the `email-writer-ext` folder.

## API Endpoint

### Generate Reply

**POST**

```
/api/email/generate
```

Example Request

```json
{
  "emailContent": "Thank you for your application. We would like to schedule an interview.",
  "tone": "Professional"
}
```

Example Response

```json
{
  "reply": "Thank you for reaching out. I appreciate the opportunity and would be happy to attend the interview."
}
```

## Future Improvements

- Support multiple AI providers
- Custom prompt templates
- Email summarization
- Multilingual reply generation
- Response regeneration
- Reply history
- Authentication and user profiles

## Screenshots

Add screenshots here:

- Gmail Integration
- AI Reply Button
- Tone Selection
- Generated Response

## Learning Outcomes

This project strengthened my understanding of:

- Full Stack Development
- REST API Design
- Spring Boot
- React and Vite
- Chrome Extension Development
- API Integration
- Prompt Engineering
- Client-Server Communication

## Author

**Isha Kedia**

GitHub: https://github.com/<your-username>

LinkedIn: https://linkedin.com/in/<your-profile>

---

If you found this project useful, consider giving it a ⭐ on GitHub.
