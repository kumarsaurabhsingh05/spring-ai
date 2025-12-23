# 🤖 AI Models in Spring Boot

This is a **proof of concept (POC)** demonstrating how to use **AI / LLM models in a Spring Boot application** using **Spring AI** and **Ollama**.

The goal of this project is to show how easily AI can be integrated into a backend application — similar to configuring any other Spring dependency.

---

## 🔹 What This POC Covers

- Running AI models **locally** using Ollama  
- Integrating LLMs with Spring Boot using Spring AI  
- Exposing a simple REST API for AI responses  
- Streaming responses using `text/event-stream` (SSE)  
- No API keys, no cloud dependency  

---

## 🧰 Tech Stack

- Java 17+
- Spring Boot 3.x
- Spring AI
- Ollama (Local LLM Runtime)
- Reactor (Flux for streaming)
- Swagger / OpenAPI

---

## ⚙️ Prerequisites

- Java 17 or higher  
- Maven  
- Ollama installed locally  

👉 Download Ollama from https://ollama.com

---

## 🚀 Setup & Run

### 1️⃣ Start Ollama and pull a model

```bash
ollama pull qwen2.5:3b
ollama run qwen2.5:3b
