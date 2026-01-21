import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import io.restassured.RestAssured;

public class Scematest {
	@Test
	public void post() {

			RestAssured.baseURI="https://api.restful-api.dev";
		        given()
				.when()
				.get("/objects/7")
				.then()
				.log().all()
				  .assertThat()
				  .body(matchesJsonSchemaInClasspath("Schema1.json"));
				  
	}
}
