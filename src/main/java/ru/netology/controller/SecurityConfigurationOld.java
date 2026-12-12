//package ru.netology.controller;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.factory.PasswordEncoderFactories;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//import static org.springframework.security.config.Customizer.withDefaults;
//
//@Configuration
//public class SecurityConfigurationOld {
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests(auth -> {
//            auth.requestMatchers(HttpMethod.GET, "/tasks").permitAll();
//            auth.requestMatchers(HttpMethod.GET, "/tasks/{id}").hasAuthority("reader");
//            auth.requestMatchers(HttpMethod.POST, "/tasks").hasAuthority("admin");
//            auth.requestMatchers(HttpMethod.PUT, "/tasks/{id}").hasAuthority("admin");
//            auth.requestMatchers(HttpMethod.DELETE, "/tasks/{id}").hasAuthority("admin");
//            auth.anyRequest().authenticated();
//        });
//
//        http.formLogin(withDefaults());
//
//        return http.build();
//    }
//
//    @Bean
//    public PasswordEncoder encoder() {
//        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
//    }
//
//    @Bean
//    public UserDetailsService users(PasswordEncoder encoder) {
//        var danil = User.withUsername("Danil")
//                .password(encoder.encode("password"))
//                .authorities("admin", "reader")
//                .build();
//
//        var maria = User.withUsername("Maria")
//                .password(encoder.encode("password2"))
//                .authorities("reader")
//                .build();
//
//        return new InMemoryUserDetailsManager(danil, maria);
//    }
//}
