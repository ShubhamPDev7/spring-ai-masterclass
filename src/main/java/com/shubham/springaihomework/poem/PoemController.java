package com.shubham.springaihomework.poem;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PoemController {

    private final ChatClient chatClient;

    private final ObjectMapper objectMapper = new ObjectMapper()
            .configure(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS, true);

    public PoemController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/poem")
    public PoemResponse getPoem(
            @RequestParam String topic,
            @RequestParam String lang
    ) throws Exception {

        String rawResponse = chatClient
                .prompt()
                .system("""
                        You are a sarcastic poet.
                        Respond ONLY with a raw JSON object.
                        No markdown, no code blocks, no extra text.
                        JSON fields: title, poem_text, rhyme_scheme
                        """)
                .user("Write a sarcastic poem about: '" + topic + "' in language: '" + lang + "'.")
                .call()
                .content();

        String cleaned = rawResponse
                .replace("```json", "")
                .replace("```", "")
                .trim();

        return objectMapper.readValue(cleaned, PoemResponse.class);
    }
}