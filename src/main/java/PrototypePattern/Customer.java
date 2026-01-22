package PrototypePattern;

import java.time.LocalDateTime;

public class Customer implements CustomerProtoype{
    private String customerId;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private String country;
    private String gender;
    private String dateOfBirth;
    private boolean isActive;
    private String customerType;
    private String registrationDate;
    private String createdBy;
    private String updatedBy;
    private LocalDateTime updatedAt;
    private LocalDateTime lastPurchaseDate;
    private String referralSource;
    private String deviceType;

    public Customer(String customerId, String firstName, String lastName, String username, String email, String phoneNumber, String address, String city, String country, String gender, String dateOfBirth, boolean isActive, String customerType, String registrationDate, String createdBy, String updatedBy, LocalDateTime updatedAt, LocalDateTime lastPurchaseDate, String referralSource, String deviceType) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.city = city;
        this.country = country;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.isActive = isActive;
        this.customerType = customerType;
        this.registrationDate = registrationDate;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
        this.updatedAt = updatedAt;
        this.lastPurchaseDate = lastPurchaseDate;
        this.referralSource = referralSource;
        this.deviceType = deviceType;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }


    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", gender='" + gender + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", isActive=" + isActive +
                ", customerType='" + customerType + '\'' +
                ", registrationDate='" + registrationDate + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                ", updatedAt=" + updatedAt +
                ", lastPurchaseDate=" + lastPurchaseDate +
                ", referralSource='" + referralSource + '\'' +
                ", deviceType='" + deviceType + '\'' +
                '}';
    }

    public Customer (Customer  prototype){
        this.customerId =  prototype.customerId;
        this.firstName =  prototype.firstName;
        this.lastName =  prototype.lastName;
        this.username =  prototype.username;
        this.email =  prototype.email;
        this.phoneNumber =  prototype.phoneNumber;
        this.address =  prototype.address;
        this.city =  prototype.city;
        this.country =  prototype.country;
        this.gender =  prototype.gender;
        this.dateOfBirth =  prototype.dateOfBirth;
        this.isActive =  prototype.isActive;
        this.customerType =  prototype.customerType;
        this.registrationDate =  prototype.registrationDate;
        this.createdBy =  prototype.createdBy;
        this.updatedBy =  prototype.updatedBy;
        this.updatedAt =  prototype.updatedAt;
        this.lastPurchaseDate =  prototype.lastPurchaseDate;
        this.referralSource =  prototype.referralSource;
        this.deviceType =  prototype.deviceType;
    }
    @Override
    public CustomerProtoype clone() {
        return new Customer(this);
    }
}
