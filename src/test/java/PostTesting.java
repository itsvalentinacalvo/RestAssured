import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.*;

public class PostTesting {

    @Test
    public void postBookingSuccessful() throws JsonProcessingException {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        LocalDate checkin = LocalDate.now().plusDays(3);
        LocalDate checkout = checkin.plusDays(2);

        BookingDates dates = new BookingDates();
        dates.setCheckin(checkin.toString());
        dates.setCheckout(checkout.toString());


        Booked booked = new Booked();
        booked.setFirstname("Valentina");
        booked.setLastname("Calvo");
        booked.setTotalprice(600);
        booked.setDepositpaid(true);
        booked.setBookingdates(dates);
        booked.setAdditionalneeds("Desayuno");

        ObjectMapper mapper = new ObjectMapper();
        String payload = mapper.writeValueAsString(booked);
        System.out.println(payload);

        Response response = RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
                .when().post("/booking");


        response.then().statusCode(418)
                .body("$", hasKey("bookingid"))
                .body("booking.firstname", equalTo("Valentina"))
                .body("booking.lastname", equalTo("Calvo"))
                .body("booking.totalprice", equalTo(600))
                .body("booking.depositpaid", equalTo(true))
                .body("booking.bookingdates.checkin", equalTo(checkin.toString()))
                .body("booking.bookingdates.checkout", equalTo(checkout.toString()))
                .body("booking.additionalneeds", equalTo("Desayuno"))
                .log().body();
    }

    @Test
    public void postBooking_WithNulls() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Booked booked = new Booked();
        booked.setFirstname(null);
        booked.setLastname(null);
        booked.setTotalprice(0);
        booked.setDepositpaid(true);
        booked.setBookingdates(null);
        booked.setAdditionalneeds(null);

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(booked)
                .post("/booking");

        response.then().statusCode(anyOf(equalTo(400), equalTo(500)))
                .log().body();
    }



}