/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

import java.util.Scanner;

/**
 *
 * @author cong thanh
 */
public class UserDTO {
    private String userID;

    @Override
    public String toString() {
        return "UserDTO{" + "userID=" + userID + ", fullName=" + fullName + ", password=" + password + ", rollID=" + rollID + ", status=" + status + '}';
    }
    private String fullName;
    private String password;
    private String rollID;
    private boolean status;

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRollID() {
        return rollID;
    }

    public void setRollID(String rollID) {
        this.rollID = rollID;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public UserDTO(String userID, String fullName, String password, String rollID, boolean status) {
        this.userID = userID;
        this.fullName = fullName;
        this.password = password;
        this.rollID = rollID;
        this.status = status;
    }

    public UserDTO() {
    }
}
   
