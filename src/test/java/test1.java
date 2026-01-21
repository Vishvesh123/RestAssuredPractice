import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.CoreMatchers.equalTo;
public class test1 {
@Test
public void Test1() {
	RestAssured.baseURI="https://api.restful-api.dev";
	        given()
	        .pathParam("id", 7)
	        .header("content-type", "application/json")
			.when()
			.get("/objects/{id}")
			.then()
			.log().all()
			  .assertThat().statusCode(200)
			  .assertThat().time(lessThan(5000L))
			  .assertThat().body("name", equalTo("Apple MacBook Pro 16"));
}
@Test
public void post() {
	String jsonString = "{\"name\":\"Apple MacBook Pro 16\",\"data\":"
			+ "{\"year\":2019,\"price\":1849.99,\"CPU model\":\"Intel Core i9\",\"Hard disk size\":\"1 TB\"}}";


		RestAssured.baseURI="https://api.restful-api.dev";
	        given()
	        .body(jsonString)
	        
			.when()
			.post("/objects")
			.then()
			.log().all()
			  .assertThat().statusCode(200)
			  .assertThat().body("status",equalTo("OK"));
			  
}
}
