# 💬 Spring Boot WebSocket Chat Room

A simple real-time chat room application built using **Spring Boot + WebSocket + STOMP + SockJS**.

This project demonstrates how to configure WebSockets in Spring Boot and build a real-time public chat room with a lightweight frontend.

---

## 🚀 Features

- Real-time public chat
- WebSocket + STOMP messaging
- SockJS fallback support
- User join & disconnect handling
- Docker support

---

## 🛠 Tech Stack

- Spring Boot
- Spring WebSocket
- STOMP Protocol
- SockJS
- HTML, CSS, JavaScript
- Gradle
- Docker

---

## 📁 Project Structure

```
springboot-websocket-chatroom
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── gradle/
│   └── wrapper/
├── src/
│   ├── main/
│   │   ├── java/com/sum/springboot_websocket_chatroom/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           ├── index.html
│   │           ├── css/
│   │           └── js/
│   └── test/
└── README.md
```

---

## 🐳 Run with Docker

Pull and run the pre-built image:

```bash
docker container run -p <host-port>:<container-port> sumanthgma4/springboot-websocket-chatroom:0.0.1-SNAPSHOT
```

Example:

```bash
docker container run -p 8080:8080 sumanthgma4/springboot-websocket-chatroom:0.0.1-SNAPSHOT
```

Then open:

```
http://localhost:8080
```

---

## ▶ Run Locally (Gradle)

```bash
./gradlew bootRun
```

Then visit:

```
http://localhost:8080
```

---

## 📌 Overview

- WebSocket endpoint configured in configuration package
- Disconnect listener implemented for session handling
- Frontend connects using SockJS + STOMP
- Messages broadcast to all connected users

---

## 👨‍💻 Author

Sumanth GM
