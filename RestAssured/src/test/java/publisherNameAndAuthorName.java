import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class publisherNameAndAuthorName {
    @Test
	public void getPublisherAndAuthorNameTest() {
    	
    Response	res=given()
    	.contentType(ContentType.JSON)
    	.when()
    	.get("https://demoqa.com/BookStore/v1/Books");
    List<String>	publisher=JsonPath.read(res.asString(),"$.books[?(@.pages>200)].publisher" );
    //System.out.println(publisher);
    List<String>	authors=JsonPath.read(res.asString(),"$.books[?(@.pages>200)].author" );
    //$.books[?(@.pages>200)].pages
    List<Integer>	pages=JsonPath.read(res.asString(),"$.books[?(@.pages>200)].pages" );
   // System.out.println(authors);
   int count=authors.size();
    for(int i=0;i<count;i++){
    	System.out.println(authors.get(i)+"---------"+publisher.get(i)+"-----"+pages.get(i));
    }
     	
	}
	
}
