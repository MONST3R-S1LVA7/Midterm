/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author sivagamasrinivasan
 */
public class Grades {
  public void gradeDetail() {
        for (EnumGrade g : EnumGrade.values()) {
            if (g != EnumGrade.INVALID) {
                System.out.println(g.name() + " : " + g.getDescription());
            }
        }
    }
}
