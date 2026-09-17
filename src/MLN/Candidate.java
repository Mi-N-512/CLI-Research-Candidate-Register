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
//q2.0
public class Candidate {
//q2.1
  
    private String studentid;
    private String name;
    private int year;
    //q2,2

    public Candidate(String insid, String inne, int inyr) {
        studentid = insid;
        name = inne;
        year = inyr;
    }

    public String getStudentid() {
        return studentid;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return name + " {" +studentid +"] " +"year" +" "+ year ;
    }
    
    
    
    
    
}
