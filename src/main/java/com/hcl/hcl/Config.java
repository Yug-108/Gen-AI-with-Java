package com.hcl.hcl;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

	
	
	
	@Bean(value="Openai")
	public ChatClient openai(OpenAiChatModel openai,ChatMemory chat) {
		
		UserAdvisor ad = new UserAdvisor();		
		MessageChatMemoryAdvisor messageChatMemoryAdvisor =MessageChatMemoryAdvisor.builder(chat).build();
		return ChatClient.builder(openai)
				.defaultAdvisors(messageChatMemoryAdvisor,ad,new SafeGuardAdvisor(List.of("Fuck")))
				.defaultOptions(OpenAiChatOptions.builder().temperature(0.6).maxTokens(1000).build())
				.build();
	}
	
	@Bean(value="Ollama")
	public ChatClient ollama(OllamaChatModel ollama) {
		return ChatClient.builder(ollama).build();
	}
	
	
	
}
