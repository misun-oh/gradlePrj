package com.human.dao;

import com.human.dto.StudentDto;
import com.human.util.ConnectionUtil;

import java.sql.*;

// 마우스 우클릭 > 이동 > 테스트
public class StudentDao {


    /**
     * 데이터 베이스에 학번과 이름이 일치하는 학생이 있으면 학생객체를
     * 없으면 null을 반환 합니다.
     * @param dto
     * @return dto 인증된 학생객체
     */
    public StudentDto login(StudentDto dto){
        String sql = """
            SELECT 	*
            FROM 	TB_STUDENT
            WHERE	STUDENT_NAME = '%s'
            AND 	STUDENT_NO = '%s'
        """.formatted(dto.getStudentName(), dto.getStudentNo());
        System.out.println("sql=================");
        System.out.println(sql);
        try (
                // try블럭이 끝날때 자원의 반납 .close()메서드를 자동으로 호출
                // 데이터 베이스 접근
                Connection con = ConnectionUtil.getConnection();
                // 쿼리를 질의객체를 생성
                Statement stmt =  con.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
        ){
            // 일치하는 학생이 있는경우
            if(rs.next()){
                System.out.println(dto.getStudentName() + "학생 로그인 성공");
                return new StudentDto(rs.getString(1),
                                        rs.getString(3),
                                        rs.getString(6));

            // 일치하는 학생이 없는 경우
            } else {
                System.out.println("로그인 실패");
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    /**
     * 데이터 베이스에 학번과 이름이 일치하는 학생이 있으면 학생객체를
     * 없으면 null을 반환 합니다.
     * @param dto
     * @return dto 인증된 학생객체
     */
    public StudentDto login_PreparedStatement(StudentDto dto){

        // 사용자의 입력값은 ?로 작성후 나중에 치환
        String sql = """
            SELECT 	*
            FROM 	TB_STUDENT
            WHERE	STUDENT_NAME = ?
            AND 	STUDENT_NO = ?
        """;
        System.out.println("sql=================");
        System.out.println(sql);
        try (
                // try블럭이 끝날때 자원의 반납 .close()메서드를 자동으로 호출
                // 데이터 베이스 접근
                Connection con = ConnectionUtil.getConnection();
                // 쿼리를 질의객체를 생성
                PreparedStatement pstmt =  con.prepareStatement(sql);

        ){
            pstmt.setString(1, dto.getStudentName());
            pstmt.setString(2, dto.getStudentNo());
            ResultSet rs = pstmt.executeQuery();


            // 일치하는 학생이 있는경우
            if(rs.next()){
                System.out.println(dto.getStudentName() + "학생 로그인 성공");
                return new StudentDto(rs.getString(1),
                        rs.getString(3),
                        rs.getString(6));

                // 일치하는 학생이 없는 경우
            } else {
                System.out.println("로그인 실패");
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
