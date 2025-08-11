<html>
<head>
    <title>Login Page</title>
</head>
<body>
	<div class="container">
	
		<pre>${ErrorMessage}</pre>
		<form action="/welcome" method="post">
		        <label for="userid">Login:</label>
		        <input type="text" id="userid" name="name" required><br><br>
	
		        <label for="password">Password:</label>
		        <input type="password" id="password" name="password" required><br><br>
	
		        <input type="submit" value="Login">
		    </form>
	</div>
</body>
</html>