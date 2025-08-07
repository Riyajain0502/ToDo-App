<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!-- If you use Spring form tags elsewhere, add: -->
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>

<head>
    <meta charset="ISO-8859-1">
    <title>View ToDo Item List</title>

    <link rel="stylesheet"
        	href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
        <link rel="stylesheet"
            href="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.css">
        <script
        	src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <script
        	src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
        <script
            src="https://cdnjs.cloudflare.com/ajax/libs/toastr.js/latest/toastr.min.js"></script>

    <style>
        a{
            color: white;
        }
        a:hover {
            color: white;
            text-decoration: none;
        }
    </style>

</head>
<body>

    <div class="container">

        <h1 class="p-3"> ToDo Item List</h1>

        <div>
            <table class="table table-bordered">
                <tr>
                    <th>Id</th>
                    <th>Title</th>
                    <th>Status</th>
                    <th>Date</th>
                    <th>Mark Completed</th>
                    <th>Edit</th>
                    <th>Delete</th>
                </tr>
                <c:forEach var="todo" items="${todos}">
                    <tr>
                        <td>${todo.id}</td>
                        <td>${todo.title}</td>
                        <td>${todo.status}</td>
                        <td><fmt:formatDate value="${todo.date}" pattern="yyyy-MM-dd" /></td>
                    <td><a href="/updateToDoStatus/${todo.id}" class="btn btn-success">Mark Complete</a></td>
                        <td><a href="/edit/${todo.id}" class="btn btn-primary">Edit</a></td>
                        <td><a href="/delete/${todo.id}" class="btn btn-danger">Delete</a></td>
                    </tr>
                </c:forEach>
            </table>

            <a href="/addtodo" class="btn btn-primary btn-block">Add New ToDo Item</a>
        </div>

        <script>
            window.onload = function() {
                var msg = "${message}";
                if (msg == "Save Success") {
                    toastr["success"]("Item added successfully!!")
                } else if (msg == "Delete Success") {
                    toastr["success"]("Item deleted successfully!!")
                } else if (msg == "Delete Failure") {
                    toastr["error"]("Some error occurred, couldn't delete item")
                } else if (msg == "Edit Success") {
                    toastr["success"]("Item updated successfully!!")
                }
                toastr.options = {
                    "closeButton": true,
                    "debug": false,
                    "newestOnTop": false,
                    "progressBar": true,
                    "positionClass": "toast-top-right",
                    "preventDuplicates": false,
                    "showDuration": "300",
                    "hideDuration": "1000",
                    "timeOut": "5000",
                    "extendedTimeOut": "1000",
                    "showEasing": "swing",
                    "hideEasing": "linear",
                    "showMethod": "fadeIn",
                    "hideMethod": "fadeOut"
                }
            }
        </script>

    </div>

</body>

</html>