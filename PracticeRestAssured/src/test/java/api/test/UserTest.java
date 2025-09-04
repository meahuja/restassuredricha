package api.test;


import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.logging.Logger;

public class UserTest
{
    Logger logger;
    Faker faker = new Faker();
    User userPayload = new User();

    @BeforeTest
    public void setupData() {

        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstname(faker.name().firstName());
        userPayload.setLastname(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password(5, 10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());
        logger.info("**************************************Started************************");

    }

    @Test(priority = 1)
    public void testPostUser() {
        Response response = UserEndPoints.createUser(userPayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println(this.userPayload.getUsername());
    }

    @Test(priority = 2)
    public void testGetUserByName() {
        Response response = UserEndPoints.readUser(this.userPayload.getUsername());
        System.out.println(this.userPayload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

    }

    @Test(priority = 3)
    public void testUpdateUserByName() {
        userPayload.setFirstname(faker.name().firstName());
        userPayload.setLastname(faker.name().lastName());
        Response response = UserEndPoints.updateUser(this.userPayload.getUsername(), userPayload);
        response.then().log().body();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 4)
    public void testDeleteUserByName() {
        Response response = UserEndPoints.deleteUser(this.userPayload.getUsername());

    }

    @Test( dataProviderClass = DataProviders.class , dataProvider = "createUserData")
    public void testpostUserbydataProvider(int id, String userid, String firstname, String lastname,
                                           String emailId, String password, String mobileno, int status) {

        User payload = new User();
        payload.setId(id);
        payload.setUsername(userid);
        payload.setFirstname(firstname);
        payload.setLastname(lastname);
        payload.setEmail(emailId);
        payload.setPassword(password);
        payload.setPhone(mobileno);
        payload.setUserStatus(status);
        Response response = UserEndPoints.createUser(payload);
        response.then().log().body();
    }
    @Test(dataProviderClass = DataProviders.class , dataProvider = "getnameData")
    public void testGetUserByDataProvider(String name) {
        Response response = UserEndPoints.readUser(name);

        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

    }
}
