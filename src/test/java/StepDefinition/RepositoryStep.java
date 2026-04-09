package StepDefinition;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import POJO.Repository;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class RepositoryStep {
	
	private static final String BASEURL = "https://api.github.com";
	private static final String TOKEN = "your-github-token";
	private Response response;
	private static int repo_id;
	private static String repo_name;
	
	@Given("Set Base URL For Repository")
	public void setBaseURL() {
		RestAssured.baseURI = BASEURL;
	}
	
	@When("I send the POST request to create a Repository to {string}")
	public void creatRepository(String endpoint, DataTable table) {
		Map<String, String> data = table.asMap();
		Repository repo = new Repository();
		repo.setName(data.get("name"));
		repo.setDescription(data.get("description"));
		repo.setIsPrivate(Boolean.parseBoolean(data.get("private")));
		response = 
				RestAssured
					.given()
						.auth()
							.oauth2(data.get("token"))
						.contentType(data.get("contentType"))
						.body(repo)
					.when()
						.post(endpoint);
		response
			.then()
				.log()
					.all();
		repo_id = response.jsonPath().getInt("id");
		repo_name = response.jsonPath().getString("name");
	}

	@When("I send GET request to get a Repository with username:{string} to {string}")
	public void getRepository(String username, String endpoint) {
		response = 
				RestAssured
					.given()
						.auth()
							.oauth2(TOKEN)
						.pathParam("owner", username)
						.pathParam("repo", repo_name)
					.when()
						.get(endpoint);
		response
		.then()
			.log()
				.all();
	}
	
	@When("I send PATCH request to update a Repository with username:{string} and description:{string} to {string}")
	public void updateRepository(String username, String isPrivate, String endpoint) {
		
		HashMap<Object,Object> repo = new HashMap<>();
		repo.put("private", Boolean.parseBoolean(isPrivate));
		
		response = 
				RestAssured
					.given()
						.auth()
							.oauth2(TOKEN)
						.contentType(ContentType.JSON)
						.body(repo)
						.pathParam("owner", username)
						.pathParam("repo", repo_name)
					.when()
						.patch(endpoint);
					
	}
	
	@When("I send DELETE request to delete a Repository with username:{string} to {string}")
	public void deleteRepository(String username, String endpoint) {
		
		try {
	        Thread.sleep(2000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
		
		response = 
				RestAssured
					.given()
						.auth()
							.oauth2(TOKEN)
						.pathParam("owner", username)
						.pathParam("repo", repo_name)
					.when()
						.delete(endpoint);
		
	}
	
	@Then("Response status should be {int}")
	public void validateStatusCode(int code) {
		Assert.assertEquals(response.getStatusCode(), code);
	}
	
	@Then("Response time should be less than {int}")
	public void validateResponseTime(int time) {
		Assert.assertTrue(response.time()<time);
	}
	
}
