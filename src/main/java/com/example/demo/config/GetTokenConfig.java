package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import feign.auth.BasicAuthRequestInterceptor;

public class GetTokenConfig implements RequestInterceptor{
	
	@Autowired
	private Environment env;

	@Override
	public void apply(RequestTemplate requestTemplate) {
		BasicAuthRequestInterceptor basicAuthRequestInterceptor = new BasicAuthRequestInterceptor(env.getProperty("open-api-client.id"), env.getProperty("open-api-client.secret"));
		basicAuthRequestInterceptor.apply(requestTemplate);
	}
}
