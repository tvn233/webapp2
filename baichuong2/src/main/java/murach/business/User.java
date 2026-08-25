package murach.business;

import java.io.Serializable;

public class User implements Serializable {
    private String firstName;
    private String lastName;
    private String email;
    private String dateOfBirth;
    private String heardFrom;
    private String wantsAnnouncements;
    private String emailAnnouncements;
    private String contactBy;

    public User() {
        this.firstName = "";
        this.lastName = "";
        this.email = "";
        this.dateOfBirth = "";
        this.heardFrom = "";
        this.wantsAnnouncements = "";
        this.emailAnnouncements = "";
        this.contactBy = "";
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getHeardFrom() { return heardFrom; }
    public void setHeardFrom(String heardFrom) { this.heardFrom = heardFrom; }

    public String getWantsAnnouncements() { return wantsAnnouncements; }
    public void setWantsAnnouncements(String wantsAnnouncements) { this.wantsAnnouncements = wantsAnnouncements; }

    public String getEmailAnnouncements() { return emailAnnouncements; }
    public void setEmailAnnouncements(String emailAnnouncements) { this.emailAnnouncements = emailAnnouncements; }

    public String getContactBy() { return contactBy; }
    public void setContactBy(String contactBy) { this.contactBy = contactBy; }
}