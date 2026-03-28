package mapper;

import entity.Student;
import java.util.ArrayList;
/**
 * 数据访问层接口：定义学生数据的CRUD操作规范
 * 职责：仅声明数据操作方法，不涉及业务逻辑和实现
 */
public interface StudentMapper {

    /**
     * 新增学生
     * @param student 学生对象（包含学号等信息）
     * @return 新增成功返回true，失败返回false（如学号已存在时返回false）
     */
    boolean add(Student student);
    // 根据学号查询学生
    Student searchByStudentId(String studentId);

    // 根据班级查询学生列表
    ArrayList<Student> searchByClassName(String className);

    // 查询所有学生
    ArrayList<Student> searchAll();

    // 修改学生信息（传入完整学生对象，覆盖原有）
    boolean update(Student student);

    // 删除学生
    boolean delete(String studentId);
    //接口里都省略了public abstract

}