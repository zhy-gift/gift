package service;

import entity.Student;
import mapper.StudentMapper;
import java.util.ArrayList;

/**
 * 业务逻辑层实现类：实现具体业务逻辑，依赖Mapper层进行数据操作
 * 职责：处理数据校验、业务规则，调用Mapper层方法完成数据操作
 */
public class StudentServiceImpl implements StudentService {
    // 依赖Mapper层（通过构造方法注入，解耦且便于测试）
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public String addStudent(Student student) {
        // 1. 校验必填字段
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty())//前面检验是否为null，后面检验是否为空字符串
             {
            return "新增失败：学号不能为空！";
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return "新增失败：姓名不能为空！";
        }

        // 2. 校验性别合法性
        if (!"男".equals(student.getGender()) && !"女".equals(student.getGender())) {
            return "新增失败：性别必须为'男'或'女'！";
        }

        // 3. 校验年龄范围
        if (student.getAge() < 18 || student.getAge() > 25) {
            return "新增失败：年龄必须在18-25岁之间！";
        }

        // 4. 调用Mapper层新增，返回结果
        boolean isSuccess = studentMapper.add(student);
        return isSuccess ? "新增成功！" : "新增失败：学号已存在！";
    }

    @Override
    public String getStudentByStudentId(String studentId) {
        // 校验学号是否为空
        if (studentId == null || studentId.trim().isEmpty()) {
            return "查询失败：学号不能为空！";
        }

        // 调用Mapper查询
        Student student = studentMapper.searchByStudentId(studentId);

        // 返回格式化的学生信息或"学生不存在"
        if (student == null) {
            return "学生不存在！";
        }

        return "学号：" + student.getStudentId() +"，姓名：" + student.getName() +"，性别：" + student.getGender() +"，年龄：" + student.getAge() + "，班级：" +  student.getClassName()+ "，专业：" +student.getMajor();
    }

    @Override
    public String getStudentsByClassName(String className) {
        // 校验班级名称是否为空
        if (className == null || className.trim().isEmpty()) {
            return "查询失败：班级名称不能为空！";
        }

        // 调用Mapper查询班级学生列表
        ArrayList<Student> students = studentMapper.searchByClassName(className);

        // 返回格式化的学生列表或"该班级暂无学生"
        if (students.isEmpty()) {
            return "该班级暂无学生！";
        }

        // 用新学的StringBuilder拼接所有学生信息
        StringBuilder sb = new StringBuilder();
        sb.append("共找到 ").append(students.size()).append(" 名学生：\n");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            sb.append("学号：").append(s.getStudentId())
                    .append("，姓名：").append(s.getName())
                    .append("，性别：").append(s.getGender())
                    .append("，年龄：").append(s.getAge())
                    .append("，班级：").append(s.getClassName())
                    .append("，专业：").append(s.getMajor());
            if (i < students.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();//将ArrayList转化成给出方法里的String
    }

    @Override
    public String getAllStudents() {
        // 调用Mapper查询所有学生
        ArrayList<Student> students = studentMapper.searchAll();

        // 返回格式化的所有学生信息或"暂无学生数据"
        if (students.isEmpty()) {
            return "暂无学生数据！";
        }

        // 同上
        StringBuilder sb = new StringBuilder();
        sb.append("共有 ").append(students.size()).append(" 名学生：\n");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            sb.append("学号：").append(s.getStudentId())
                    .append("，姓名：").append(s.getName())
                    .append("，性别：").append(s.getGender())
                    .append("，年龄：").append(s.getAge())
                    .append("，班级：").append(s.getClassName())
                    .append("，专业：").append(s.getMajor());
            if (i < students.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public String updateStudent(Student student) {
        // 校验学号是否存在
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            return "修改失败：学号不能为空！";
        }

        // 检查学生是否存在
        Student existing = studentMapper.searchByStudentId(student.getStudentId());
        if (existing == null) {
            return "修改失败：学生不存在！";
        }

        // 校验要修改的字段（性别、年龄等规则同新增）
        // 姓名：不为空,回车表示跳过，所以我认为不用加上空的判断，但是AI为了健壮性建议加上。
       /* if (student.getName() != null && student.getName().trim().isEmpty()) {
            return "修改失败：姓名不能为空！";
        }*/

        // 性别：不为空，必须为"男"或"女"
        if (student.getGender() != null && !student.getGender().trim().isEmpty()) {
            if (!"男".equals(student.getGender()) && !"女".equals(student.getGender())) {
                return "修改失败：性别必须为'男'或'女'！";
            }
        }
        // 年龄：如果传入值不为0，则校验范围
        if (student.getAge() != 0 && (student.getAge() < 18 || student.getAge() > 25)) {
            return "修改失败：年龄必须在18-25岁之间！";
        }

        Student updated = new Student();
        updated.setStudentId(student.getStudentId());
        // 姓名：不为空则更新
        if (student.getName() != null && !student.getName().trim().isEmpty()) {
            updated.setName(student.getName());
        } else {
            updated.setName(existing.getName());
        }
        // 性别：不为空则更新
        if (student.getGender() != null && !student.getGender().trim().isEmpty()) {
            updated.setGender(student.getGender());
        } else {
            updated.setGender(existing.getGender());
        }
        // 年龄：不为0则更新
        if (student.getAge() != 0) {
            updated.setAge(student.getAge());
        } else {
            updated.setAge(existing.getAge());
        }
        // 班级：不为空则更新
        if (student.getClassName() != null) {
            updated.setClassName(student.getClassName());
        } else {
            updated.setClassName(existing.getClassName());
        }
        // 专业：不为空则更新
        if (student.getMajor() != null) {
            updated.setMajor(student.getMajor());
        } else {
            updated.setMajor(existing.getMajor());
        }

        // 调用Mapper更新
        boolean isSuccess = studentMapper.update(updated);
        return isSuccess ? "修改成功！" : "修改失败！";
    }

    @Override
    public String deleteStudent(String studentId) {
        // 校验学号是否为空
        if (studentId == null || studentId.trim().isEmpty()) {
            return "删除失败：学号不能为空！";
        }

        // 检查学生是否存在
        Student existing = studentMapper.searchByStudentId(studentId);
        if (existing == null) {
            return "删除失败：学生不存在！";
        }

        // 调用Mapper删除
        boolean isSuccess = studentMapper.delete(studentId);
        return isSuccess ? "删除成功！" : "删除失败！";
    }
}