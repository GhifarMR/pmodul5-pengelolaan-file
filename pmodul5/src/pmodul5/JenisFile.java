/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pmodul5;

import java.io.File;
import javax.swing.filechooser.FileFilter;

/**
 *
 * @author macbookair
 */

public class JenisFile extends FileFilter{
    private String[] s;
    
    JenisFile(String[] sArg) {
        s = sArg;
    }
    
    public boolean accept(File fArg) {
        if(fArg.isDirectory()) {
            return true;
        }
        
        for(int i = 0; i < s.length; i++) {
                if(fArg.getName().toLowerCase().endsWith(s[i].toLowerCase())) {
                return true;
            }
        }
        
        return false;
    }
    
    public String getDescription() {
        String tmp = "";
       
        for(int i = 0; i < s.length; i++) {
            tmp += "*" + s[i] + " ";
        }
        
        return tmp;
    }
}
