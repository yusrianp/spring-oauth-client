package com.example.demo.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.client.GetTokenClient;
import com.example.demo.client.OpenApiClient;
import com.example.demo.dto.TokenRequestDTO;
import com.example.demo.dto.TokenResponseDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OpenApiService {
		
	final
	GetTokenClient getTokenClient;
		
    public OpenApiService(GetTokenClient getTokenClient) {
        this.getTokenClient = getTokenClient;
    }
    
    @Autowired
    private ObjectMapper objectMapper;
    
	@Autowired
	private OpenApiClient openApiClient;
    
	public Map<String, Object> insertEmployee(Map<String, Object> request){
		
		Map<String, Object> result = new HashMap<>();
		
		
		try {
			
			String bearerToken = "Bearer " + getToken().getAccessToken();
			System.out.println("Token : "+bearerToken);				
			
			result = openApiClient.insert(bearerToken, request);
						
		}catch(feign.RetryableException e) {
			
			e.printStackTrace();
			result.put("RC", "H68");
			result.put("RD", e.getMessage());
			return result;
			
		}catch (Exception e2) {
			e2.printStackTrace();
			result.put("RC", "H68");
			result.put("RD", e2.getMessage());
			return result;
		}
		
		return result;

	}
    
	public TokenResponseDTO getToken() throws JsonProcessingException {
		
		TokenResponseDTO response = getTokenClient.get(new TokenRequestDTO());
		
        String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(response);

		System.out.println("response token : "+json);

		return response;
	}
		
}
