package com.human.dao;

import com.human.dto.StudentDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
// 하나의 테스트 파일안에 여러개의 테스용 메서드를 생성
// 검증용 메서드 (arrert..메서드) 제공
class StudentDaoTest {

    StudentDao dao = new StudentDao();

    @Test
    void login_success(){
        StudentDto dto = new StudentDto("A240002", "이서연", "");
        StudentDto loginUser = dao.login(dto);
        System.out.println(loginUser.getStudentName()+"님 환영합니다.");

        // 검증 : loginUser가  null이 아니면 성공
        assertNotNull(loginUser);
    }

    @Test
    void login_fail(){
        StudentDto dto = new StudentDto("A240001", "이서연", "");
        StudentDto loginUser = dao.login(dto);

        // 검증 : loginUser가  null이면 성공
        // assert 예측해서 검증
        assertNull(loginUser);
    }

    @Test
    /**
     * 사용자 입력값을 제대로 검증하거나 분리하지 않고 SQL 쿼리에 그대로 합칠 때,
     * 공격자가 악의적인 SQL 구문을 끼워 넣어 데이터베이스를 조작·탈취하는 웹 보안 취약점
     */
    void login_SQL_Injection(){
        StudentDto dto = new StudentDto("A240001", "이서연' OR '1'='1", "");
        StudentDto loginUser = dao.login(dto);

        // 검증 : loginUser가  null이면 성공
        // assert 예측해서 검증
        assertNull(loginUser);
    }

    @Test
    void login_PreparedStatement(){
        // SQL_Injection 공격 방어가 가능!
        StudentDto dto = new StudentDto("A240001", "이서연' OR '1'='1", "");
        StudentDto loginUser = dao.login_PreparedStatement(dto);

        // 검증 : loginUser가  null이면 성공
        // assert 예측해서 검증
        assertNull(loginUser);
    }


    // 테스트용 메서드에는 @Test 어노테이션을 붙여 주어야 함!
    // 메서드만 실행 할 수도 있고
    // 파일 전체를 실행 할수 있다!
    @Test
    void test() {
        StudentDto dto = new StudentDto();
        System.out.println("테스트 실행");
        // 테스트의 실행결과 검증
        // 예측한값 실제값을 입력해서 검증
        // 검증용 메서드
        assertEquals(true, true);
    }

    @Test
    void test1(){
        // sout
        System.out.println("테스트1 실행");
        assertEquals(true, false);
    }
}