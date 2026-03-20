package RestAssured;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class TestExamples {

	 @Test
	    public void test1() {

	        Response response = given()
                    .header("x-api-key", "reqres_05830fc434124f668f1ded891c2e4c44")
                .when()
                .get("https://reqres.in/api/users");

	     
	       System.out.println("Status code is " + response.getStatusCode());
	       System.out.println("content type is " + response.getContentType());
	       System.out.println("body is " + response.getBody());
	       System.out.println("response body in string as " + response.getBody().asString());
	       System.out.println("response status line in string as " + response.getStatusLine());
	       System.out.println("response status line in string as " + response.getHeader("content-type"));
	       int statuscode = response.getStatusCode();
	       Assert.assertEquals(statuscode, 200);
	       System.out.println(response.prettyPrint());
	       
	       
	      
	    }
}
