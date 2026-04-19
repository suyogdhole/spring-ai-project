package com.example.ai.ai_demo.service;

import java.io.FileOutputStream;
import java.io.IOException;

import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.ai.audio.tts.TextToSpeechResponse;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.OpenAiAudioSpeechOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.stereotype.Service;

@Service
public class AudioService {

	private final OpenAiAudioSpeechModel audioModel;
	
	public AudioService(OpenAiAudioSpeechModel audioModel) {
		this.audioModel = audioModel;
	}
	
	public String getAudioFromText(String text) {
		
		OpenAiAudioSpeechOptions options = OpenAiAudioSpeechOptions.builder()
				.model("tts-1")
				.voice(OpenAiAudioApi.SpeechRequest.Voice.NOVA)
				.responseFormat(OpenAiAudioApi.SpeechRequest.AudioResponseFormat.MP3)
				.speed(1.0)
				.build();
		
		TextToSpeechPrompt speachText = new TextToSpeechPrompt(text, options);
		TextToSpeechResponse response = audioModel.call(speachText);
		
		byte[] audioArray =  response.getResult().getOutput();
		
		try(FileOutputStream io = new FileOutputStream("voice.mp3")){
			io.write(audioArray);
			System.out.println("Audio File is generated !!!");
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
		
		return "Audio data is generated for given text";
	}

}
