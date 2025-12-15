package pages;

import Base.BaseFile;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.Assert.*;

public class FirstTest extends BaseFile {
    @Parameters({"url"})
    @Test(groups = {"Smoke"})
    public void PrintURL(String myURL) {
      System.out.println(myURL);
    }


    @Test(dataProvider = "DataForScreenshot")
    public void getScreenshot(String url) throws IOException {
        driver.get(url);
        getSS();


    }

    @Test(dataProvider = "DataForLogin")
    public void GiveLoginCreds(String email, String pass) {
        System.out.println(email);
        System.out.println(pass);


    }

    @DataProvider
    public Object[] DataForScreenshot(){
        Object[] DataList = new Object[6];
        DataList[0] = "https://www.google.com";
        DataList[1] = "https://www.facebook.com";

        DataList[2] = "https://www.youtube.com";
        DataList[3] = "https://www.google.com";

        DataList[4]= "https://www.instagram.com";
        DataList[5] = "https://www.programiz.com/java-programming/online-compiler/";

        return DataList;

    }

    @DataProvider
    public Object[][] DataForLogin(){
        Object[][] DataList = new Object[3][2];
        DataList[0][0] = "vidit.ch009@gmail.com";
        DataList[0][1] = "17147714aA@";

        DataList[1][0] = "vchauhan@wasl.ae";
        DataList[1][1] = "Noida@20";

        DataList[2][0]= "viditadmin@wasl.ae";
        DataList[2][1] = "17147714aA$";

        return DataList;

    }



}

