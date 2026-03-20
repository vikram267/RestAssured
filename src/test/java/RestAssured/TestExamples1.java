package RestAssured;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;
import org.json.simple.JSONObject;

public class TestExamples1 {
	
	 @Test
	    public void createUser() {

		 baseURI ="https://reqres.in/api";
		 
		 Response response = given().header("x-api-key", "reqres_05830fc434124f668f1ded891c2e4c44")
			        .when()
		            .get("/users?page=2");
		 response.prettyPrint();
		 
		 response.then().statusCode(200).body("data[0].first_name", equalTo("Michael"));
		 response.then().statusCode(200).body("data.first_name", hasItems("Michael","Lindsay","Tobias","Byron","George","Rachel"));
		 
		 
}
	 
	 @Test
	 public void postUser() {
		 
		 JSONObject json = new JSONObject();
		 
		 json.put("name", "Vikram");
		 json.put("job", "QA Analyst");
		 
		 System.out.println(json.toJSONString());
		 
		 baseURI ="https://reqres.in/api";
		 
		 given().header("x-api-key", "reqres_05830fc434124f668f1ded891c2e4c44").
		 header("Content-type","application/json").contentType(ContentType.JSON).
		 accept(ContentType.JSON).
		 body(json.toJSONString()).
		 when().post("/users").then().statusCode(201).log().all();
	 }



}
