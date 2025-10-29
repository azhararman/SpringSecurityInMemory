package in.azharit.config;
import org.springframework.security.core.userdetails.User;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class InmemoryConfig {
	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/contact").permitAll()
	                .requestMatchers("/user").hasRole("USER")
	                .requestMatchers("/admin").hasRole("ADMIN")
	                .anyRequest().authenticated()

	                
	            )
	            .formLogin();
	            

	        return http.build();
	    }

	    @Bean
	    public UserDetailsService userDetailsService() {
	        PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();

	        UserDetails user1 = User.builder()
	            .username("azhar")
	            .password(encoder.encode("azhar123"))
	            .roles("USER")
	            .build();

	        UserDetails user2 = User.builder()
	            .username("arman")
	            .password(encoder.encode("arman123"))
	            .roles("ADMIN")
	            .build();

	        return new InMemoryUserDetailsManager(user1, user2);
	    }
	

}
