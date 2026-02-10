import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class publisherAndTitleName {
    @Test
	public void getPublisherAndTileNameTest() {
		
	Response	res=given()
		.contentType(ContentType.JSON)
		.when()
		.get("https://demoqa.com/BookStore/v1/Books");
	List<String> publisher = JsonPath.read(res.asString(), "$.books[*].publisher");
    List<String> author = JsonPath.read(res.asString(), "$.books[*].author");
    List<String> title = JsonPath.read(res.asString(), "$.books[*].title");

    int count = author.size();

    List<HashMap<String, String>> list = new ArrayList<>();

    for (int i = 0; i < count; i++) {

        HashMap<String, String> map = new HashMap<>();

        map.put("Publisher", publisher.get(i));
        map.put("Author", author.get(i));
        map.put("Title", title.get(i));

        list.add(map);
    }

    for (HashMap<String, String> data : list) {
        System.out.println(data);
        System.out.println("---------------------");
    }
}
}
