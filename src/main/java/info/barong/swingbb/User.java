package info.barong.swingbb;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public record User(
		long userid,
		String username,
		@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime createDate,
		@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime updateDate) {
}
