<%-- 学生情報変更JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:import url="/common/base.jsp" >
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="scripts"></c:param>

	<c:param name="content">
		<section>
			<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">学生情報変更</h2>
			<form action="StudentUpdateExecute.action" method="post">
			<input type="hidden" name="studentNo" value="${student.studentNo}" />
				<div>
					<label for="ent_year">入学年度</label>
					<p><input name="ent_year" value="${student.entYear}" readonly></p>
				</div>
				<div>
					<label for="no">学生番号</label><br>
					<p><input value="${student.studentNo}" readonly></p>
				</div>
				<div>
					<label for="name">氏名</label><br>
					<input class="form-control" type="text" id="name" name="name" value="${student.studentName }" required maxlength="30" placeholder="氏名を入力してください" />
				</div>
				<div class="mx-auto py-2">
					<label for="class_num">クラス</label>
					<select class="form-select" id="class_num" name="class_num">
						<c:forEach var="num" items="${class_num_set }">
							<%-- 現在のnumと選択されていたclass_numが一致していた場合selectedを追記 --%>
							<option value="${num }" <c:if test="${num==student.classNum }">selected</c:if>>${num }</option>
						</c:forEach>
					</select>
				</div>
				<div>
					<label>在学中</label>
					<input type="checkbox" name="isAttend" value="true"
   					 <c:if test="${student.attend}">checked</c:if>>
				</div>
				<div class="mx-auto py-2">
					<button type="submit" class="btn btn-secondary" id="create-button" name="end">変更</button>
				</div>
			</form>
			<a href="StudentList.action">戻る</a>
		</section>
	</c:param>
</c:import>