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
		 map.put("name", "Vikram");
		 map.put("job", "QA Analyst");
		 
		 JSONObject json = new JSONObject(map);
		 
		 given()
		    .header("x-api-key", "reqres_05830fc434124f668f1ded891c2e4c44")
		    .contentType(ContentType.JSON)
		    .accept(ContentType.JSON)
		    .body("{\"name\":\"Vijay\",\"job\":\"DEV\"}")
		.when()
		    .post("/users")
		.then()
		    .statusCode(201)
		    .body("name", equalTo("Vijay"))
		    .body("job", equalTo("DEV"))
		    .body("id", notNullValue())
		    .body("createdAt", notNullValue())
		    .log().all();
		 
}}
