package com.farmdirect.farmdirect_backend.chat;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> body) {
        String userMessage = body.get("message");

        // ✨ Simple free chatbot logic (NO API KEY required)
        String reply = generateReply(userMessage);

        return Map.of("reply", reply);
    }

    private String generateReply(String msg) {
        msg = msg.toLowerCase();

        if (msg.contains("weather")) {
            return "🌦️ The weather is good for sowing wheat today!";
        }
        if (msg.contains("crop")) {
            return "🌱 Based on current trends, millets are profitable this season.";
        }
        if (msg.contains("fertilizer")) {
            return "🧪 Use NPK 20-20-0 for balanced soil nutrition.";
        }
        if (msg.contains("hello") || msg.contains("hi")) {
            return "👋 Hello farmer! How can I help you today?";
        }

        return "🤖 I’m here to help! Ask me about crops, weather, soil, fertilizers, or schemes.";
    }
}
