package mapper;

import entity.Student;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

/**
 * 数据访问层实现类：用HashMap模拟数据库，实现StudentMapper接口的方法
 * 职责：仅处理数据存储和读取，不做任何业务校验（校验交给Service层）
 */
public class StudentMapperImpl implements StudentMapper {

    // 用HashMap存储学生数据：key=学号（唯一），value=学生对象
    private final Map<String, Student> studentMap = new HashMap<>();

    @Override
    public boolean add(Student student) {
        // 若学号已存在，新增失败（返回false）；否则存入map（返回true）
        String studentId = student.getStudentId();
        if (studentMap.containsKey(studentId)) {
            return false;
        }
        studentMap.put(studentId, student);//put-添加键值对，若键已存在则替换值，返回旧值（若无则返回 null）
        return true;
    }
    @Override         //根据学号查询
    public Student searchByStudentId(String studentId) {
        return studentMap.get(studentId);//get-返回键对应的值，若键不存在则返回 null，所以不需要向add一样的判断句
    }

    @Override            //根据班名查询
    public ArrayList<Student> searchByClassName(String className) {
        ArrayList<Student> result = new ArrayList<>();//创建列表
        // 遍历所有学生，将班级相同的加入列表
        ArrayList<Student> studentList = new ArrayList<>(studentMap.values());//此处借助AI，让其告诉我HashMap的遍历，但是由于还不大会，就用了ArrayList来写。

        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            if (className.equals(student.getClassName())) {
                result.add(student);
            }
        }
        return result;
    }

    @Override         //查询所有学生
    public ArrayList<Student> searchAll() {
        // 将map中的所有值转换为ArrayList返回
        return new ArrayList<>(studentMap.values());//
    }

    @Override         //修改学生信息
    public boolean update(Student student) {
        String studentId = student.getStudentId();
        // 模仿add写的
        if (!studentMap.containsKey(studentId)) {
            return false;
        }
        studentMap.put(studentId, student);//项目提示中出现
        return true;
    }

    @Override          //删除学生
    public boolean delete(String studentId) {

        return studentMap.remove(studentId) != null;//remove同get一样不需要判断
    }


}