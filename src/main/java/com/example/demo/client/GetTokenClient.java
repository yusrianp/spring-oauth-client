package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.config.GetTokenConfig;
import com.example.demo.dto.TokenRequestDTO;
import com.example.demo.dto.TokenResponseDTO;

@FeignClient(name = "open-api-token", url = "${open-api-client.host}", configuration = GetTokenConfig.class)
public interface GetTokenClient {
	
	@PostMapping(value = "${open-api-client.path}", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	TokenResponseDTO get(TokenRequestDTO tokenRequestDTO);

}
