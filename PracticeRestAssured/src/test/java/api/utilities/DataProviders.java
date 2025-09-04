package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

@DataProvider
    public static Object[][] createUserData() {
        return new Object[][]
                {
                        {1, "richa_", "richa", "narang", "richa01@gmail.com", "123456789", "9056528989", 0},
                };
    }

    @DataProvider
    public static Object[][] getnameData()
    {
        return new Object[][]
                {
                        { "richa"} ,
                };
    }
}




