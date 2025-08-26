package com.springsecuritybasicdemo.security;

import com.springsecuritybasicdemo.service.CustomerService1;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
    @EnableWebSecurity
    public class SecurityConfig
  {
      @Bean
      public UserDetailsService userDetailsService()
      {
        return new CustomerService1();
      }
      @Bean
      public AuthenticationProvider authenticationProvider()
      {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService());
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
      }

      @Bean
      public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
          // Configure HTTP security here
       http.authorizeHttpRequests(authorize
                          -> {
                      authorize.requestMatchers("/api/**").permitAll();

                      authorize.requestMatchers("/customer/**").permitAll();
                   authorize.requestMatchers("/swagger-ui/index.html").permitAll().anyRequest().authenticated();
                  })

                  // Enable form login for authenticating users
                  .formLogin(Customizer.withDefaults()).
          logout(logout->logout.permitAll());
          return http.build();
      }


     /* @Bean
      public InMemoryUserDetailsManager userDetailsService(PasswordEncoder passwordEncoder) {
          UserDetails user = User.withUsername("user")
                  .password(passwordEncoder.encode("password"))
                  .roles("USER")
                  .build();

          UserDetails admin = User.withUsername("admin")
                  .password(passwordEncoder.encode("admin"))
                  .roles("USER", "ADMIN")
                  .build();

          return new InMemoryUserDetailsManager(user, admin);
      }*/

      @Bean
      public PasswordEncoder passwordEncoder() {

          return new BCryptPasswordEncoder();
      }



      }



