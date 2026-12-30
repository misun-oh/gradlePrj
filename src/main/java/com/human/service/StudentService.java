package com.human.service;

import com.human.dao.StudentDao;
import com.human.dto.StudentDto;

public class StudentService {
    private StudentDao studentDao = new StudentDao();

    // 사용자의 학번과 이름 받아서 사용자객체를 생성및 반환
    public StudentDto login(String studentNo, String studentName){
        // 1. 파라메터 검증
        if("".equals(studentNo)){
            System.out.println("학번은 필수 입력 값입니다.");
            return null;
        }
        if("".equals(studentName)){
            System.out.println("이름은 필수 입력 값입니다.");
            return null;
        }


        return studentDao.login_PreparedStatement(new StudentDto(studentNo, studentName, ""));

    }


}
