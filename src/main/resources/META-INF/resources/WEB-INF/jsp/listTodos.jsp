    <%@ include file = "common/header.jspf" %>
	<%@ include file = "common/navigation.jspf" %>
	<div class="container">
	<h2>Your todos :</h>	
	<hr></hr>
	<table class="table">
		<thead>
			<tr>
			<!--<th>Id</th>-->
			<th>username</th>
			<th>Description</th>
			<th>Target Date</th>
			<th>Is Done?</th>
			<th></th>
			<th></th>
			</tr>
		</thead>
		<tbody>
	<c:forEach items="${todos}" var="todo">
		<tr>
			<!--<td>${todo.id}</td><-->
			<td>${todo.username}</td>
			<td>${todo.description}</td>
			<td>${todo.targetdate}</td>
			<td>${todo.done}</td>
			<td> <a href="delete-todo?id=${todo.id}" class="btn btn-warning"> Delete </td>
			<td> <a href="update-todo?id=${todo.id}" class="btn btn-success"> Update </td>
		</tr>
	</c:forEach>	
	</tbody>
	</table>
	<a href="add-todo" class="btn btn-success">Add Todo</a>
	</div>
	
	<%@ include file = "common/footer.jspf" %>