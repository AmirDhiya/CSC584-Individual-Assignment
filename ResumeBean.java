/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.csc584.model;

/**
 *
 * @author Amir
 */
public class ResumeBean {
    
    private String Name;
    private String studentID;
    private String Email;
    private String programCode;
    private String careerObjective;
    private double CGPA;
    private double yearsOfExperience;
    private String techSkill;
    private int numOfSkill;
    private boolean available;

    public ResumeBean(String Name, String studentID, String Email, String programCode, String careerObjective, double CGPA, double yearsOfExperience, String techSkill, boolean available) {
        this.Name = Name;
        this.studentID = studentID;
        this.Email = Email;
        this.programCode = programCode;
        this.careerObjective = careerObjective;
        this.CGPA = CGPA;
        this.yearsOfExperience = yearsOfExperience;
        this.techSkill = techSkill;
        this.available = available;
    }

    public void setNumOfSkill(int numOfSkill) {
        this.numOfSkill = numOfSkill;
    }

    public ResumeBean(int numOfSkill) {
        this.numOfSkill = numOfSkill;
    }

    public int getNumOfSkill() {
        return numOfSkill;
    }

    public String getName() {
        return Name;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getEmail() {
        return Email;
    }

    public String getProgramCode() {
        return programCode;
    }

    public String getCareerObjective() {
        return careerObjective;
    }

    public double getCGPA() {
        return CGPA;
    }

    public double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public String getTechSkill() {
        return techSkill;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public void setProgramCode(String programCode) {
        this.programCode = programCode;
    }

    public void setCareerObjective(String careerObjective) {
        this.careerObjective = careerObjective;
    }

    public void setCGPA(double CGPA) {
        this.CGPA = CGPA;
    }

    public void setYearsOfExperience(double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public void setTechSkill(String techSkill) {
        this.techSkill = techSkill;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public double calculateStrength_0535(){
        int L1 = 5;
        int L2 = 3;
        
        double base = 50 + (L1*5);
        double exp = getYearsOfExperience()*5;
        double skill = getNumOfSkill() * (L2+2);
        double total = base+exp+skill;
        
        if(total>100){
            total = 100.0;
        }
        else if(total<0){
            total = 0.0;
        }
        return total;       
        
    }
}
