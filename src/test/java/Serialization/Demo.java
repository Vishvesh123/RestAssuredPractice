package Serialization;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;
public class Demo {
public static void main(String [] arg) {
	Product product=new Product();
	product.setName("HP 16");
	Data data=new Data();
	data.setYear(2019);
	data.setPrice(1849.99);
	data.setCpuModel("Intel Core i9");
	data.setHardDiskSize("1 TB");
	product.setData(data);
	RestAssured.baseURI="https://api.restful-api.dev/objects";
	given()
	.contentType(ContentType.JSON)
	.body(product)
	.when()
	.post()
	.then()
	.log().all();
}
}
