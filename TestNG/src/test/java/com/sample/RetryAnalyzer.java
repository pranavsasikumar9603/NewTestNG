package com.sample;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{

int i =1, j= 3;

public boolean retry(ITestResult result) {
	if(i<j) {
		i++;
		return true;
	}
	
	else return false;
		

}
}
