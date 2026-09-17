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
public class CandidatePaperUI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CandidatePaperManagger cpm = new CandidatePaperManagger();
        cpm.sortbyyear();
        System.out.println(cpm.displayAllCandidates());
      
        
        
        
        
        
        
    }
    
}
