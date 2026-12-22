package info.barong.swingbb;

import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SwingbbApplication {

	private final UserRepository userRepository;

	public SwingbbApplication(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SwingbbApplication.class, args);
	}

	@GetMapping("/")
	public String home() {
		return "Swingbb is running. Try /hello?name=Alice.";
	}

	@GetMapping("/hello")
	public ResponseEntity<?> hello(@RequestParam(defaultValue = "World") String name) {
		return userRepository.findByUsername(name)
				.<ResponseEntity<?>>map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(Map.of("error", "User not found: " + name)));
	}

}
