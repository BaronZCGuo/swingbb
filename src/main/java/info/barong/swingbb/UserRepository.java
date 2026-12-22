package info.barong.swingbb;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

	private final JdbcTemplate jdbcTemplate;

	public UserRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public Optional<User> findByUsername(String username) {
		return jdbcTemplate.query("""
				SELECT userid, username, create_date, update_date
				FROM users
				WHERE username = ?
				""", (rs, rowNum) -> new User(
				rs.getLong("userid"),
				rs.getString("username"),
				rs.getObject("create_date", LocalDateTime.class),
				rs.getObject("update_date", LocalDateTime.class)), username)
				.stream()
				.findFirst();
	}

}
