package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 * @author Ahsan Habib
 */
public class LoginFormTest 
{

	/*
	 * @Test public void testStudentIdentity() { String studentId = "222156077";
	 * Assert.assertNotNull("Student ID is null", studentId); }
	 * 
	 * @Test public void testStudentName() { String studentName = "Amelia";
	 * Assert.assertNotNull("Student name is null", studentName); }
	 * 
	 * @Test public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode() {
	 * LoginStatus status = LoginForm.login(null, null); Assert.assertTrue(
	 * status.isLoginSuccess() == false ); }
	 */
	
	/*
	 * Write more test functions below.
	 */
	/*===========================================================================
	 * 						*** MY TESTS ***
	 * 		(listed in same order as they appear in my decision table)
	 * ===========================================================================
	 */
	@Test
	public void testEmptyUsername_EmptyPassword_DontCareValCode() {
    	System.out.println("Test:	Empty username, empty password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Empty Username, ValidateCode = False");
		LoginStatus myStatus = LoginForm.login(null, null);
        
        System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");

    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}

	@Test
	public void testEmptyUsername_WrongPassword_DontCareValCode() {      
        System.out.println("Test:	Empty username, wrong password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Empty Username, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login(null, "badpassword");

        System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");

    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
	
	@Test
	public void testEmptyUsername_CorectPassword_DontCareValCode() {
        System.out.println("Test:	Empty username, correct password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Empty Username, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login(null, "amelia_pass");

        System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");

    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
	
	@Test
	public void testWrongUsername_EmptyPassword_DontCareValCode() {
        System.out.println("Test:	Wrong username, empty password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Empty Username, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login("wronguser", "wrongpass");
    	
        System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");
        
    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
	
	@Test
	public void testWrongUsername_WrongPassword_DontCareValCode() {
        System.out.println("Test:	Wrong username, wrong password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Credential Mismatch, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login("wronguser", "wrongpass");    	
        
    	System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");
        
    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
	@Test
	public void testWrongUsername_CorrectPassword_DontCareValCode() {       
        System.out.println("Test:	Wrong username, correct password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Credential Mismatch, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login("wronguser", "amelia_pass");   	
        
    	System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");
        
    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
	
	@Test
	public void testCorrectUsername_EmptyPassword_DontCareValCode() {        
        System.out.println("Test:	Correct username, empty password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Empty Password, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login("amelia", null);	
        
    	System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");
        
    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
	
	@Test
	public void testCorrectUsername_WrongPassword_DontCareValCode() {
        System.out.println("Test:	Correct username, wrong password, 'Don't care' validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = Credential Mismatch, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login("amelia", "wrongpass");
        
    	System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");
        
    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
	
	@Test
	public void testCorrectUsername_CorrectPassword_EmptyValCode() {
        System.out.println("Test:	Correct username, correct password, Empty validation code ");
        System.out.println("Expected outputs: 	loginSuccess = false,	errorMsg = 123456, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login("amelia", "amelia_pass");
        
    	System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(null) + "]");
        
    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode(null));   
    	System.out.println();
	}
	
	@Test
	public void testCorrectUsername_CorrectPassword_WrongValCode() {
        System.out.println("Test:	Correct username, correct password, wrong validation code ");
        System.out.println("Expected outputs: 	loginSuccess = true,	errorMsg = 123456, ValidateCode = false");
    	LoginStatus myStatus = LoginForm.login("amelia", "amelia_pass");
        
    	System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode("321abc") + "]");
        
    	Assert.assertFalse(myStatus.isLoginSuccess());   
    	Assert.assertFalse(LoginForm.validateCode("321abc"));   
    	System.out.println();
	}
	
	@Test
	public void testCorrectUsername_CorrectPassword_CorrectValCode() {
        System.out.println("Test:	Correct username, correct password, correct validation code ");
        System.out.println("Expected outputs: 	loginSuccess = true,	errorMsg = 123456, ValidateCode = true");
    	LoginStatus myStatus = LoginForm.login("amelia", "amelia_pass");
        
    	System.out.println("Actual outputs: " + myStatus + ",  [ValidateCode = " + LoginForm.validateCode(myStatus.getErrorMsg()) + "]");
        
    	Assert.assertTrue(myStatus.isLoginSuccess());   
    	Assert.assertTrue(LoginForm.validateCode(myStatus.getErrorMsg()));   
    	System.out.println();
	}
}
