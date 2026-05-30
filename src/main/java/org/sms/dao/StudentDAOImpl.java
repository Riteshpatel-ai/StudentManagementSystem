package org.sms.dao;

import org.sms.model.Student;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class StudentDAOImpl implements StudentDao {
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Student> studentRowMapper = (rs, rowNum) -> new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("course"),
            rs.getString("email")
    );

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void addStudent(Student student) {
        String sql =
                "insert into student(id,name,course,email) values(?,?,?,?)";

        jdbcTemplate.update(sql,
                student.getId(),
                student.getName(),
                student.getCourse(),
                student.getEmail());
    }

    @Override
    public Student getStudentById(int id) {
        String sql = "select id, name, course, email from student where id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, studentRowMapper, id);
        } catch (EmptyResultDataAccessException ex) {
            return null;
        }
    }

    @Override
    public List<Student> getAllStudents() {
        String sql = "select id, name, course, email from student order by id";
        return jdbcTemplate.query(sql, studentRowMapper);
    }

    @Override
    public void updateStudent(Student student) {
        String sql = "update student set name = ?, course = ?, email = ? where id = ?";
        jdbcTemplate.update(sql,
                student.getName(),
                student.getCourse(),
                student.getEmail(),
                student.getId());
    }

    @Override
    public void deleteStudent(int id) {
        String sql = "delete from student where id = ?";
        jdbcTemplate.update(sql, id);
    }

}

