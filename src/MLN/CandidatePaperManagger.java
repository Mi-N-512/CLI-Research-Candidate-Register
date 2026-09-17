/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MLN;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Contributor
 */
public class CandidatePaperManagger {

    Candidate[] cArr = new Candidate[20];

    public CandidatePaperManagger() {
        try {
            Scanner scFile = new Scanner(new File("candidates.txt"));
            for (int i = 0; i < 20; i++) {
                String line = scFile.nextLine();
                Scanner scLine = new Scanner(line).useDelimiter("#");
                scLine.next();
                scLine.next();
                scLine.nextInt();
                cArr[20] = new Candidate(line, line, i);
                scLine.close();
            }
            scFile.close();

        } catch (FileNotFoundException ex) {

            System.out.println("File not found exception " + ex);
        }
    }

    public String displayAllCandidates() {
        String r = "";
        for (int i = 0; i < cArr.length; i++) {
            r += cArr[i] + "\n";
        }
        return r;
    }

    public void sortbyyear() {
        for (int i = 0; i < cArr.length-1; i++) {
            for (int j = i+1; j < cArr.length; j++) {
                if ((cArr[j]).getYear() < (cArr[i]).getYear()) {
                    Candidate temp = cArr[i];
                    cArr[i] = cArr[j];
                    cArr[j] = temp;
                }
            }
        }
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
}//

