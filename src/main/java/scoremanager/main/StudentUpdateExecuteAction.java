package scoremanager.main;

import java.util.HashMap;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

	    HttpSession session = req.getSession();
	    Teacher teacher = (Teacher) session.getAttribute("user");

	    StudentDao studentDao = new StudentDao();
	    Map<String, String> errors = new HashMap<>();

	    // パラメータ取得
	    int ent_year = Integer.parseInt(req.getParameter("ent_year"));
	    String student_no = req.getParameter("studentNo"); // ← 修正
	    String student_name = req.getParameter("name");
	    String class_num = req.getParameter("class_num");
	    boolean isAttend = req.getParameter("isAttend") != null; // ← 追加

	    // DBから既存データ取得 ← ★重要
	    Student student = studentDao.get(student_no);

	    // 存在チェック
	    if (student == null) {
	        errors.put("1", "学生情報が存在しません");
	    }

	    // 入学年度チェック
	    if (ent_year == 0) {
	        errors.put("2", "入学年度を選択してください");
	    }
	    if (teacher == null) {
	    	throw new Exception("ログイン情報がありません");
	    }
	    

	    if (errors.isEmpty()) {

	        // 既存データに上書き ← ★ここが更新
	        student.setStudentName(student_name);
	        student.setEntYear(ent_year);
	        student.setClassNum(class_num);
	        student.setAttend(isAttend);
	        student.setSchool(teacher.getSchool());

	        // 更新処理（saveじゃなくupdateが理想）
	        studentDao.save(student); // ※DAOがupdate対応ならOK

	        req.getRequestDispatcher("student_update_done.jsp").forward(req, res);

	    } else {

	        req.setAttribute("errors", errors);
	        req.setAttribute("student", student); // 再表示用

	        req.getRequestDispatcher("StudentUpdate.action").forward(req, res);
	    }
	}
}


