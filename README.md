# 🤖 Spring AI Masterclass

Hands-on Spring AI exercises built as part of a Spring AI course.

## 🚀 Tech Stack
- Java 21 + Spring Boot 3.3
- Spring AI 2.0
- Groq (free LLM API)

## ⚙️ Setup

### 1. Get a free Groq API key
Sign up at [console.groq.com](https://console.groq.com) → API Keys → Create key

### 2. Set environment variable
```bash
export GROQ_API_KEY=your_groq_api_key_here
```

### 3. Run
```bash
./mvnw spring-boot:run
```

---

## ✅ Exercise 1 — The Sarcastic Poet

`GET /poem?topic={t}&lang={l}` — generates a sarcastic poem and returns structured JSON.

```bash
GET http://localhost:8080/poem?topic=mondays&lang=english
```

```json
{
  "title": "The Joy of Mondays",
  "poem_text": "Oh, joy of joys, the day is here,\nAnother chance to weep and fear...",
  "rhyme_scheme": "ABAB"
}
```