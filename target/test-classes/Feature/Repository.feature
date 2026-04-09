Feature: Repository Handler
	Background: 
		Given Set Base URL For Repository
		
	Scenario Outline: Handle CRUD Repo Operation
		When I send the POST request to create a Repository to "/user/repos"
			|token|your-github-token|
			|contentType|application/json|
			|name|<name>|
			|description|<description>|
			|private|<private>|
		Then Response status should be 201
		And Response time should be less than 5000
		When I send GET request to get a Repository with username:"AbishD22092004" to "/repos/{owner}/{repo}"
		Then Response status should be 200
		And Response time should be less than 5000
		When I send PATCH request to update a Repository with username:"AbishD22092004" and description:"false" to "/repos/{owner}/{repo}"
		Then Response status should be 200
		And Response time should be less than 5000
		When I send DELETE request to delete a Repository with username:"AbishD22092004" to "/repos/{owner}/{repo}"
		Then Response status should be 204
		And Response time should be less than 5000
	Examples:
		|name|description|private|
		|PROJ_01|DESC_PROJ_001|true|
		|PROJ_02|DESC_PROJ_002|false|
		|PROJ_03|DESC_PROJ_003|false|
	
		