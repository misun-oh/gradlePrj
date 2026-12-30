package com.human;

import com.human.controller.StudentController;
import com.human.util.ConnectionUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {

    public static void main(String[] args) {

        System.out.println("--------------------------------");
        System.out.println("학사관리 시스템에 오신걸 환영합니다.");
        System.out.println("--------------------------------");
        StudentController controller = new StudentController();
        while(true){
            controller.runLogin();
        }



//        Connection con = ConnectionUtil.getConnection();
//        try {
//            Statement stmt = con.createStatement();
//            ResultSet rs = stmt.executeQuery("select * from tb_student");
//            rs.next();
//            String no = rs.getString(1);
//            String name = rs.getString(2);
//            // sout
//            System.out.println(no + "/" + name);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
    }
}