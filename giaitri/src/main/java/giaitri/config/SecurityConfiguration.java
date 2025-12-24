package giaitri.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfiguration {
	
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            // Tắt CSRF (thường dùng cho REST API)
            .csrf(csrf -> csrf.disable())

            // Cấu hình phân quyền request
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/**").permitAll()
            )

            // Kiểu đăng nhập
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable());

        return http.build();
    }
}
