/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MLN;

/**
 *
 * @author Contributor
 */
public class ResearchPaper {

    private String title;
    private String department;
    private boolean meetsdeptrequirements;
    private String reqCode;
    private String studentID;
    public static final int DEANMINPAGES = 200;

    public ResearchPaper(String inTE, String inDT, boolean inMDR, String inRC, String inSID) {
        title = inTE;
        department = inDT;
        meetsdeptrequirements = inMDR;
        reqCode = inRC;
        studentID = inSID;
    }

    public String getTitle() {
        return title;
    }

    public String getDepartment() {
        return department;
    }

    public String getStudentID() {
        return studentID;
    }

    public boolean getMeetsdeptrequirements() {
        return meetsdeptrequirements;
    }

    @Override
    public String toString() {
        return "Title: " + getTitle() + "\n"
                + "Author: " + getStudentID() + "\n"
                + "Meets: " + department + "'s requirements: " + meetsdeptrequirements;
    }

    public boolean onDeansList() {
        int pages = Integer.parseInt(reqCode.substring(0, reqCode.length() - 2));
        boolean peerReviewed = reqCode.charAt(reqCode.length() - 2) == 'T';
        boolean fieldResearch = reqCode.charAt(reqCode.length() - 1) == 'T';
        return meetsdeptrequirements && pages >= DEANMINPAGES && peerReviewed && fieldResearch;
    }

}
