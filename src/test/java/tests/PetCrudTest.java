package tests;


	import org.testng.annotations.Test;
import org.testng.AssertJUnit;
	import base.BaseTest;
	import Client.PetClient;
	import io.restassured.response.Response;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	import pojo.*;

	import java.util.List;

	public class PetCrudTest extends BaseTest {

	    static long petId = System.currentTimeMillis();

	    @Test(priority = 1)
	    public void createPetTest() {

	        Category category = new Category();
	        category.id = 1;
	        category.name = "Dog";

	        Tag tag = new Tag();
	        tag.id = 1;
	        tag.name = "bulldog";

	        Pet pet = new Pet();
	        pet.id = petId;
	        pet.category = category;
	        pet.name = "Rocky";
	        pet.photoUrls = List.of("photo1");
	        pet.tags = List.of(tag);
	        pet.status = "available";

	        Response response = PetClient.createPet(pet);

	        AssertJUnit.assertEquals(response.statusCode(), 200);
	        AssertJUnit.assertEquals(response.jsonPath().getString("name"), "Rocky");
	        AssertJUnit.assertEquals(response.jsonPath().getString("status"), "available");
	    }

	    @Test(priority = 2)
	    public void getPetTest() {
	        Response response = PetClient.getPet(petId);

	        AssertJUnit.assertEquals(response.statusCode(), 200);
	        AssertJUnit.assertEquals(response.jsonPath().getLong("id"), petId);
	        AssertJUnit.assertEquals(response.jsonPath().getString("name"), "Rocky");
	    }

	    @Test(priority = 3)
	    public void updatePetStatusTest() {

	        Pet pet = new Pet();
	        pet.id = petId;
	        pet.name = "Rocky";
	        pet.photoUrls = List.of("photo1");
	        pet.status = "sold";

	        Response response = PetClient.updatePet(pet);

	        AssertJUnit.assertEquals(response.statusCode(), 200);
	        AssertJUnit.assertEquals(response.jsonPath().getString("status"), "sold");
	    }

	    @Test(priority = 4)
	    public void deletePetTest() {
	        Response response = PetClient.deletePet(petId);
	        AssertJUnit.assertEquals(response.statusCode(), 200);
	    }

	    @Test(priority = 5)
	    public void verifyPetDeletedTest() {
	        Response response = PetClient.getPet(petId);
	        AssertJUnit.assertEquals(response.statusCode(), 404);
	    }

	    //  NEGATIVE TEST CASES

	    @Test(priority = 6)
	    public void getNonExistentPetTest() {
	        Response response = PetClient.getPet(999999999);
	        AssertJUnit.assertEquals(response.statusCode(), 404);
	    }
	}


