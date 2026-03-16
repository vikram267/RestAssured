package RestAssured;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class TestExamples {

	 @Test
	    public void test1() {

	        Response response = get("https://reqres.in/api/users/2");

	     
	       System.out.println("Status code is " + response.getStatusCode());
	       System.out.println("content type is " + response.getContentType());
	       System.out.println("body is " + response.getBody());
	       
	      
	    }
}
