package com.human.controller;

import com.human.dto.StudentDto;
import com.human.service.StudentService;
import com.human.util.ScannerUtil;

public class StudentController {
    // 초기화하지 않으면 기본값 (null)
    StudentService studentService = new StudentService();
    public void runLogin(){
        // 사용자로부터 학번과 이름을 입력 받아서 변수에 저장
        String studentNo = ScannerUtil.getString("학번 > ");
        String studentName = ScannerUtil.getString("이름 > ");

        System.out.println(studentNo);
        System.out.println(studentName);

        // 로그인 메서드 호출
        StudentDto loginUser = studentService.login(studentNo, studentName);
        if(loginUser != null){
            System.out.println(loginUser.getStudentName() + "님 환영합니다.");

            System.out.println("메뉴를 선택 해주세요");

        } else {
            System.out.println("로그인에 실패했습니다. 계정정보를 확인해주세요.");
        }
    }
}
