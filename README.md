# 💬 Spring Boot WebSocket Chat Application

A real-time chat application built using **Spring Boot** and **WebSockets**, enabling instant messaging between multiple users. This project demonstrates full-duplex communication between client and server using STOMP protocol over WebSocket.

---

## 🚀 Features

* 🔄 Real-time messaging
* 👥 Multiple users can join and chat
* 📡 WebSocket-based communication
* 🧠 STOMP protocol for message handling
* 🎯 Simple and clean UI
* 🔔 User join/leave notifications

---

## 🛠️ Tech Stack

* **Backend:** Spring Boot
* **Frontend:** HTML
* **WebSocket Protocol:** STOMP
* **Build Tool:** Maven
* **Server:** Embedded Tomcat

---

## 📂 Project Structure

```
springboot-chat-app/
│── src/
│   ├── main/
│   │   ├── java/com/example/chat/
│   │   │   ├── config/        # WebSocket Configuration
│   │   │   ├── controller/    # Chat Controller
│   │   │   ├── model/         # Message Model
│   │   │   └── ChatApplication.java
│   │   └── resources/
│   │       ├── static/        # HTML
│   │       └── application.properties
│── pom.xml
│── README.md
```

---

## 🧩 How It Works

1. Client connects to WebSocket server.
2. Uses STOMP protocol to send/receive messages.
3. Messages are broadcasted to all connected users.
4. Server handles join/leave events.

---

## 🔧 Future Improvements

* ✅ Private messaging
* ✅ Authentication & Authorization (Spring Security)
* ✅ Message persistence (Database)
* ✅ Typing indicators
* ✅ File sharing

---


## 🙌 Acknowledgements

* Spring Boot Documentation
* WebSocket & STOMP Protocol Guides

---

## 📬 Contact

If you have any questions or suggestions, feel free to reach out!

---

⭐ **If you like this project, don't forget to give it a star!**
