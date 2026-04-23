package scoremanager.main;

import java.util.List;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentUpdateAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		String no = req.getParameter("no");

	    HttpSession session = req.getSession();
	    Teacher teacher = (Teacher)session.getAttribute("user");

	    ClassNumDao classNumDao = new ClassNumDao();
	    List<String> list = classNumDao.filter(teacher.getSchool());

	    
	    StudentDao studentDao = new StudentDao();
	    Student student = studentDao.get(no);

	    req.setAttribute("class_num_set", list);
	    req.setAttribute("student", student);

	    req.getRequestDispatcher("student_update.jsp").forward(req, res);
	}
	}


