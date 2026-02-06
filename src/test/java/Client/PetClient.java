package Client;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class PetClient {

	    public static Response createPet(Object body) {
	        return RestAssured.given()
	                .header("Content-Type", "application/json")
	                .body(body)
	                .post("/pet");
	    }

	    public static Response getPet(long petId) {
	        return RestAssured.given()
	                .get("/pet/" + petId);
	    }

	    public static Response updatePet(Object body) {
	        return RestAssured.given()
	                .header("Content-Type", "application/json")
	                .body(body)
	                .put("/pet");
	    }

	    public static Response deletePet(long petId) {
	        return RestAssured.given()
	                .delete("/pet/" + petId);
	    }
	}

