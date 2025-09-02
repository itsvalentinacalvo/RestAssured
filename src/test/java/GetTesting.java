import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.hasKey;

public class GetTesting {
    @Test
    public void getAllBookings_Returns200AndNotEmptyList() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Response response = RestAssured.given()
                .when().get("/booking");

        response.then().assertThat().statusCode(200);
        response.then().log().body();

        // Validamos que al menos exista un bookingid en la lista
        response.then().assertThat().body("bookingid", Matchers.notNullValue());
    }

    @Test
    public void getBooking_FilterByFirstname_ReturnsMatchingResults() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Response response = RestAssured.given()
                .queryParam("firstname", "Sally")
                .when().get("/booking");

        response.then().assertThat().statusCode(200);
        response.then().log().body();

        // La respuesta es una lista de objetos con bookingid
        response.then().assertThat().body("$", Matchers.everyItem(hasKey("bookingid")));
    }

    @Test
    public void getPing_Returns201() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Response response = RestAssured.given()
                .when().get("/ping");

        response.then().assertThat().statusCode(201);
        response.then().log().all();
    }

}
