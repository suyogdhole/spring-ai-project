package com.example.ai.ai_demo.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TextService {
	
	@Autowired
	private ChatModel chatModel;
	
	
	public String generateAIText(String text) {
		OpenAiChatOptions options = OpenAiChatOptions.builder()
				.model("gpt-5.1")
				.maxCompletionTokens(500)
				.temperature(0.9)
				.build();
		ChatResponse response =		
		         chatModel.call(new Prompt(text,options));
		
		
		return response.getResult().getOutput().getText();
	}

}
