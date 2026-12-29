package AI;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


@Service
public class GeminiChatService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final WebClient webClient = WebClient.create();

    public String chat(String userMessage) {

        // Build the system context for your app
        String systemPrompt = """
            You are a helpful assistant for a home appliance service booking app.
            You help customers with:
            - Booking services for AC, Fridge, Washing Machine, etc.
            - Explaining available services
            - Helping identify appliance problems
            - Guiding through the booking process
            Keep replies short, friendly, and helpful.
            If the customer describes a problem, suggest the right service.
            """;

        // Build request body
        Map<String, Object> requestBody = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(
                    Map.of("text", systemPrompt + "\nCustomer: " + userMessage)
                ))
            )
        );

        // Call Gemini API
        Map response = webClient.post()
            .uri(apiUrl + "?key=" + apiKey)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(requestBody)
            .retrieve()
            .bodyToMono(Map.class)
            .block();

        // Extract reply text
        try {
            List candidates = (List) response.get("candidates");
            Map first = (Map) candidates.get(0);
            Map content = (Map) first.get("content");
            List parts = (List) content.get("parts");
            Map part = (Map) parts.get(0);
            return (String) part.get("text");
        } catch (Exception e) {
            return "Sorry, I could not understand. Please try again!";
        }
    }
}