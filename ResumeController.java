/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.csc584.controller;

import com.csc584.model.ResumeBean;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author Amir
 */
public class ResumeController extends HttpServlet {

    // If someone opens the servlet directly, send them back to the form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("resumeForm.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // My values: L1 = 5, L2 = 3
        int L1 = 5;
        int L2 = 3;

        // ---------- Get data from the form ----------
        String name = request.getParameter("name");
        String studentID = request.getParameter("studentID");
        String email = request.getParameter("email");
        String programCode = request.getParameter("programCode");
        String careerObjective = request.getParameter("careerObjective");
        String cgpaText = request.getParameter("CGPA");
        String yearsText = request.getParameter("yearsOfExperience");
        String availableText = request.getParameter("available");
        String token = request.getParameter("securityToken_0535");
        String[] skills = request.getParameterValues("techSkills");

        // ---------- 1. Check for errors ----------
        boolean hasError = false;
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Resume Result</title></head>");
        out.println("<body>");

        // Check email domain
        if (email == null || !email.endsWith("@student.uitm.edu.my")) {
            out.println("<p style='color:red'>Error: Email must end with @student.uitm.edu.my</p>");
            hasError = true;
        }

        // Check CGPA between 0.00 and 4.00
        double cgpa = 0;
        try {
            cgpa = Double.parseDouble(cgpaText);
            if (cgpa < 0.00 || cgpa > 4.00) {
                out.println("<p style='color:red'>Error: CGPA must be between 0.00 and 4.00</p>");
                hasError = true;
            }
        } catch (Exception e) {
            out.println("<p style='color:red'>Error: CGPA must be a number</p>");
            hasError = true;
        }

        // Check hidden token = L1 + L2
        if (token == null || !token.equals(String.valueOf(L1 + L2))) {
            out.println("<p style='color:red'>Error: Invalid security token</p>");
            hasError = true;
        }

        if (hasError) {
            // history.back() keeps what the user already typed
            out.println("<a href='javascript:history.back()'>Go back to the form</a>");
            out.println("</body></html>");
            return;
        }

        // ---------- Prepare the data ----------
        double years = 0;
        try {
            years = Double.parseDouble(yearsText);
        } catch (Exception e) {
            years = 0;
        }

        boolean available = "true".equals(availableText);

        int numOfSkill = 0;
        String skillList = "None";
        if (skills != null) {
            numOfSkill = skills.length;
            skillList = String.join(", ", skills);
        }

        // ---------- Create the bean ----------
        ResumeBean resumeBean = new ResumeBean(name, studentID, email, programCode,
                careerObjective, cgpa, years, skillList, available);
        resumeBean.setNumOfSkill(numOfSkill);

        // ---------- 2. Save into session ----------
        HttpSession session = request.getSession();

        // Edit counter
        Integer editCount = (Integer) session.getAttribute("editCount");
        if (editCount == null) {
            editCount = 0;
        }
        editCount++;
        session.setAttribute("editCount", editCount);

        // Edit limit = L1 + 5
        if (editCount > (L1 + 5)) {
            out.println("<h3>You have reached your edit limit for this session!</h3>");
            out.println("</body></html>");
            return;
        }

        // Save the resume object using the Student ID in the key name
        session.setAttribute("candidate_" + studentID + "_profile", resumeBean);

        // ---------- Show a preview ----------
        double score = resumeBean.calculateStrength_0535();

        out.println("<h2>Resume Submitted Successfully</h2>");
        out.println("<p>Name: " + resumeBean.getName() + "</p>");
        out.println("<p>Student ID: " + resumeBean.getStudentID() + "</p>");
        out.println("<p>Email: " + resumeBean.getEmail() + "</p>");
        out.println("<p>Program Code: " + resumeBean.getProgramCode() + "</p>");
        out.println("<p>CGPA: " + resumeBean.getCGPA() + "</p>");
        out.println("<p>Career Objective: " + resumeBean.getCareerObjective() + "</p>");
        out.println("<p>Years of Experience: " + resumeBean.getYearsOfExperience() + "</p>");
        out.println("<p>Technical Skills: " + resumeBean.getTechSkill() + "</p>");
        out.println("<p>Available for Internship: " + (resumeBean.isAvailable() ? "Yes" : "No") + "</p>");
        out.println("<h3>Profile Strength Score: " + score + " %</h3>");
        out.println("<p>Edits this session: " + editCount + " / " + (L1 + 5) + "</p>");
        out.println("<a href='ResumeBean.html'>Edit profile</a>");
        out.println("</body></html>");
    }

    @Override
    public String getServletInfo() {
        return "Resume controller servlet";
    }

}