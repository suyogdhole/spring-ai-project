package com.example.ai.ai_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ai.ai_demo.service.AudioService;
import com.example.ai.ai_demo.service.ImageService;
import com.example.ai.ai_demo.service.TextService;

@RestController
public class FirstAIController {
	
	@Autowired
	private TextService testService;
	
	@Autowired
	private AudioService audioService;
	
	@Autowired
	private ImageService imageService;
	
	@GetMapping("/getText")
	public String generateText(@RequestParam String text) {
		
		return testService.generateAIText(text);
		
	}
	
	@GetMapping("/hello")
	public String sayHallo() {
		
		return "How are u !!!";
		
	}
	
	@GetMapping("/getAudio")
	public String generateAudio(@RequestParam String text) {
		
		return audioService.getAudioFromText(text);
		
	}
	
	@GetMapping("/getImage")
	public String generateImage(@RequestParam String text) {
		
		return imageService.generateImage(text);		
	}
	

}
