package com.example.labWork3.models;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Long id;
    private String name;
    private String surname;
    private int exam;
    private String mark;

    public String getGrade(int exam) {
        if(exam>=90){
            return "A";
        } else if (exam>=75 && exam<=89) {
            return "B";
        } else if (exam>=60 && exam<=74) {
            return "C";
        } else if (exam>=50 && exam<=59) {
            return "D";
        } else {
            return "F";
        }
    }

}
