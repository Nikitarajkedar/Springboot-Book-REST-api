package com.cjc.app;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class Application {
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // Form security बंद
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // सर्व requests allow
            );
// sabhi end point ki security band  ho gai .permit all se
        return http.build();
    }
@Bean
public ModelMapper  getModelMapper() {
	ModelMapper modelMapper=new ModelMapper();
	//yane jecva 2 object map hot tevha to sarv map kart asto null dekhil jari apn pach kartane pathavle nahi tari tya mule apne ithe setSkipNullEnabled(true);yane null value update nahi honar mnanun hi line garjechi ahe
	modelMapper.getConfiguration().setSkipNullEnabled(true);
	return modelMapper;
}
	
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
