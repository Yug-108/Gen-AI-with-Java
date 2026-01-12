package com.hcl.hcl;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;



@RestController
public class ChatController {
	
	public ChatController(ChatMemory chat) {
		this.chat=chat;
	}

	@Autowired
	@Qualifier(value="Openai")
	private ChatClient client;
	
	private ChatMemory chat;

	@Value(value="classpath:/Prompts/User.st")
	private Resource user;
	
	@Value(value="classpath:/Prompts/System.st")
	private Resource sys;
	
	
	
	@GetMapping("/chat")
	public ResponseEntity<String> chat(@RequestParam("q") String query,@RequestHeader("user") String user){
		
		
		return ResponseEntity.ok(client.prompt().advisors(a->a.param(chat.CONVERSATION_ID,user )).user(query).system(s->s.text(sys)).call().content());
		
	}
	
	
	
	
	
	@GetMapping("/chat1")
	public ResponseEntity<String> chat1(@RequestParam("q") String query){
		

		PromptTemplate  pt = PromptTemplate.builder().resource(user).build();
		Message muser = pt.createMessage(Map.of("name", "Yugandhar"));
		Prompt puser = new Prompt(muser);
		
		SystemPromptTemplate st = SystemPromptTemplate.builder().resource(sys).build();
		Message msys = st.createMessage();
		Prompt psys = new Prompt(msys,muser);
		
		return ResponseEntity.ok(client.prompt(psys).call().content());
	}
	 
	@GetMapping("/entity")
	public List<Lang> language(@RequestParam("q") String query) {
		
		return client.prompt(query).call().entity(new ParameterizedTypeReference<List<Lang>>() {});
	}
}
