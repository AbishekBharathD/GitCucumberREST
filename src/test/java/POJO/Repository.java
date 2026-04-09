package POJO;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Repository {

	private String name;
	private String description;
	
	@JsonProperty("private")
	private Boolean isPrivate;
	
}
