package Base;


import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;

public class Listeners extends BaseFile implements ITestListener {
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }

    @Override
    public void onTestSkipped(ITestResult result) {
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            getSS();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test is Success listener told us");
    }

    @Override
    public void onTestStart(ITestResult result) {
    }
// ITestListener interface have all the method which are required
    // to be implemented by the listener class

}
