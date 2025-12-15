<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>

<!DOCTYPE html>
<html>
<head>
    <title>Actions Page</title>
</head>
<body>

<s:form action="datainsert" method="post">
    <s:textfield name="student.name" label="Enter Student name"/>
    <s:textfield name="student.dateOfBirth" type="date" label="Enter Date of birth"/>
    <s:textfield name="student.bloodGroup" label="Enter Blood group"/>
    <s:textfield name="student.gender" label="Enter gender"/>
    <s:textfield name="student.rollNum" label="Enter Roll number"/>
    <s:textfield name="student.email" label="Enter your email"/>
    <s:textfield name="student.phone" label="Enter your phone number"/>
    <s:textfield name="student.address" label="Enter your address"/>
    <s:submit value="Submit"/>
</s:form>




</body>
</html>
