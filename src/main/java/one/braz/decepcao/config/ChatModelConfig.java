package one.braz.decepcao.config;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * Configuração do ChatModel para LangChain4j
 */
@Configuration
public class ChatModelConfig {

    @Value("${langchain4j.openai.base-url:http://localhost:44079/v1}")
    private String baseUrl;

    @Value("${langchain4j.openai.timeout:300}")
    private Integer timeoutSeconds;

    @Bean
    public ChatModel chatModel() {
        return OpenAiChatModel.builder()
                .baseUrl(baseUrl)
                .timeout(Duration.ofSeconds(timeoutSeconds))
                .logRequests(true)
                .logResponses(true)
                .build();
    }
}
