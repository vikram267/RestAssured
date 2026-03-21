package RestAssured;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class TestExamples2 {

	@Test
	
	public void patchTest() {
		
		 baseURI ="https://reqres.in/api";	
		 
		 HashMap<String,Object> map = new HashMap<>();
		 map.put("name", "Vijay");
		 map.put("job", "DEV");
		 map.put("id", "46");
		 map.put("createdAt", equalTo("2026-03-21T10:20:30.123Z"));
		 
		 JSONObject json = new JSONObject(map);
		 
		 Response response =	
				 given()
		    .header("x-api-key", "reqres_05830fc434124f668f1ded891c2e4c44")
		    .contentType(ContentType.JSON)
		    .accept(ContentType.JSON)
		    .body(json.toJSONString())
		.when()
		    .put("/users/2");
		 response.prettyPrint();
		 response.then()
		    .statusCode(200)
		    .body("name", equalTo("Vijay"))
		    .body("job", equalTo("DEV"))
		    .body("id", notNullValue())
		    .body("createdAt", notNullValue());
		 
		 
		    
		 
}}
