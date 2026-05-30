package com.namastemart.service;

import com.namastemart.beans.UserBean;
import java.util.List;

public interface UserService {

	public String registerUser(String userName, Long mobileNo, String emailId, String address, int pinCode, String password, byte[] userImage);
	
	public String registerUser(UserBean user);
	public boolean isRegistered(String emailId);
	public String isValidCredential(String emailId, String password);
	public UserBean getUserDetails(String emailId, String password);
	public boolean updateUserDetails(UserBean user);
	public String getFName(String emailId);
	public String getUserAddr(String userId);
	
	//methods for user management
	public List<UserBean> getAllUsers(); // Retrieve a list of all users
	public void activateUser(String userId); //Activate a user
	public void deactivateUser(String userId); //Deactivate a user
	public void deleteUser(String userId); //Deleted a user
}
