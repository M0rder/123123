package model;

import java.time.LocalDate;

public class Client {
    private Long id;
    private boolean idSet;
    private String  firstName;
    private String lastName;
    private LocalDate birthDate;

    public Client(Long id, String firstName, String lastName, LocalDate birthDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setId(Long id){
        if (idSet){
            throw new IllegalStateException("ID уже установлен и не может быть изменён");
        }
        this.id = id;
        idSet = true;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString(){
        return "{id = " + id + "; " +
                "firstName = " + firstName + "; " +
                "lastName = " + lastName + "; " +
                "birthDate = " + birthDate + "} ";

    }
}
