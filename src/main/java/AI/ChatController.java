package AI;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    @Autowired
    private GeminiChatService geminiChatService;

    // Load chat page
    @GetMapping("/chat/test")
    public String chatPage() {
        return "chat"; // chat.html thymeleaf page
    }

    // Handle customer message
    @PostMapping("/chat/send")
    @ResponseBody
    public Map<String, String> sendMessage(@RequestBody Map<String, String> request) {
        String userMessage = request.get("chatMessages");
        System.out.println(userMessage);
        String reply = geminiChatService.chat(userMessage);
        return Map.of("reply", reply);
    }
}