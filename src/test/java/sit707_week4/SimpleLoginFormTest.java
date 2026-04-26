package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

public class SimpleLoginFormTest {

	// condition alternative 1 - successful outcome, correct user name and correct password
	@Test
	public void testValidUsernameValidPassword() {
		String username = "testuser";
		String password = "testpass";
		Assert.assertTrue(SimpleLoginForm.login(username, password) == "success");
	}

	// condition alternative 2 - unsuccessful outcome, incorrect user name and control password
	@Test
	public void testInvalidUsernameValidPassword() {
		String username = "wronguser";
		String password = "testpass";
		Assert.assertTrue(SimpleLoginForm.login(username, password) == "username mismatch");
	}
	
	// condition alternative 3 - unsuccessful outcome, correct user name and incorrect password
	@Test
    public void testValidusernameInvalidPassword()
    {
		String username = "testuser";
		String password = "wrongpass";
		Assert.assertTrue(SimpleLoginForm.login(username, password) == "password mismatch");
    }
	
	/*
	 * // extra test case for invalid data type for user name input - expected to
	 * show error
	 * 
	 * @Test public void testInvalidUsernameDataTypeValidPassword() { int username =
	 * 100; String password = "testpass";
	 * Assert.fail(SimpleLoginForm.login(username, password)); }
	 * 
	 * // extra test case for invalid data type for password input - expected to
	 * show error
	 * 
	 * @Test public void testValidUsernameInvalidPasswordDataType() { String
	 * username = "testuser"; int password = 200;
	 * Assert.fail(SimpleLoginForm.login(username, password)); }
	 */
	

}
