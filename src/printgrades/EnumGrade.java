/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author Owner
 */
public enum EnumGrade {
    A_PLUS("EXCELLENT"),
    A("VERY GOOD"),
    B("GOOD"),
    C("SATISFACTORY"),
    INVALID("NOT VALID CODE"); 

    // ---------- fields ----------
    private final String description;

    // ---------- constructor ----------
    EnumGrade(String description) {
        this.description = description;
    }

    // ---------- methods ----------
    public String getDescription() {
        return description;
    }
}
