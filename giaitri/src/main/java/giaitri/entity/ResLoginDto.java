package giaitri.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResLoginDto {
	@NotBlank(message = "Username is not empty")
	private String username;
	@NotBlank(message = "Password is not empty")
	private String password;
}
