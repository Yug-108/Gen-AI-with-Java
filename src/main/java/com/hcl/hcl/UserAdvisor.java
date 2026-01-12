package com.hcl.hcl;

import java.util.logging.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;

import reactor.core.publisher.Flux;

public class UserAdvisor implements CallAdvisor,StreamAdvisor{

	Logger logger =  Logger.getLogger(this.getName());
	
	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.getClass().getName();
	}

	@Override
	public int getOrder() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest,
			StreamAdvisorChain streamAdvisorChain) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
		// TODO Auto-generated method stub
		
		logger.info("Just Started ");
		logger.info("MAX_TOKENS "+chatClientRequest.prompt().getOptions().getMaxTokens());
		ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
		logger.info("TEXT "+chatClientResponse.chatResponse().getResult().getOutput().getText());
		logger.info("Total Tokens "+chatClientResponse.chatResponse().getMetadata().getUsage().getTotalTokens());
		
		return chatClientResponse;
	}

}
