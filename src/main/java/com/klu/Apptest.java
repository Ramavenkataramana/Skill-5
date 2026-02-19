package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Apptest {
    public static void main(String args[]) {
        ApplicationContext ctx =
            new ClassPathXmlApplicationContext("beans.xml");

        Student st = ctx.getBean(Student.class);
        st.display();

        StudentSetter str = ctx.getBean(StudentSetter.class);
        str.setDisplay();

        StudentConstructor sc = ctx.getBean(StudentConstructor.class);
        sc.conDisplay();

        StudentField sf = ctx.getBean(StudentField.class);
       sf.fieldDisplay();
    }
}
