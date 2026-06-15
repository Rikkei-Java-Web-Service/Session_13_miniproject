# Employee Management API - Mini Project Session 13

Project hoàn chỉnh theo đề bài **Java Web Service - Employee Management API**.

## 1. Công nghệ sử dụng

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- H2 In-Memory Database
- Spring Validation
- Spring AOP
- SLF4J Logging
- JUnit 5 + Mockito + MockMvc
- Maven

## 2. Cấu trúc thư mục chính

```text
src/main/java/com/example/employeemanagement/
├── aspect/LoggingAspect.java
├── controller/EmployeeController.java
├── exception/EmployeeNotFoundException.java
├── exception/ErrorResponse.java
├── exception/GlobalExceptionHandler.java
├── model/Employee.java
├── repository/EmployeeRepository.java
├── service/EmployeeService.java
└── EmployeeManagementApplication.java

src/main/resources/
├── application.properties
└── data.sql

src/test/java/com/example/employeemanagement/
├── controller/EmployeeControllerTest.java
└── service/EmployeeServiceTest.java

postman/
└── EmployeeManagement.postman_collection.json
```

## 3. Chạy project

Mở project bằng IntelliJ IDEA, đợi Maven tải dependency, sau đó chạy file:

```text
src/main/java/com/example/employeemanagement/EmployeeManagementApplication.java
```

Hoặc chạy bằng terminal:

```bash
mvn spring-boot:run
```

## 4. Chạy Unit Test

```bash
mvn test
```

Project có đủ:

- `EmployeeServiceTest`: 5 test case
- `EmployeeControllerTest`: 4 test case

## 5. H2 Database

H2 Console:

```text
http://localhost:8080/h2-console
```

Thông tin đăng nhập:

```text
JDBC URL: jdbc:h2:mem:employeedb
User Name: sa
Password: để trống
```

## 6. API Endpoints

| Method | Endpoint | Chức năng | Status thành công |
|---|---|---|---|
| GET | `/api/employees` | Lấy danh sách nhân viên | 200 OK |
| GET | `/api/employees/{id}` | Xem chi tiết nhân viên | 200 OK |
| POST | `/api/employees` | Thêm nhân viên mới | 201 Created |
| PUT | `/api/employees/{id}` | Cập nhật toàn bộ nhân viên | 200 OK |
| DELETE | `/api/employees/{id}` | Xóa nhân viên | 204 No Content |

## 7. Request Body mẫu cho POST / PUT

```json
{
  "fullName": "Nguyen Van A",
  "department": "Engineering",
  "salary": 15000000
}
```

## 8. Validate dữ liệu

- `fullName`: không được rỗng
- `department`: không được rỗng
- `salary`: phải lớn hơn 0

Nếu sai dữ liệu, API trả về `400 Bad Request`.

## 9. Logging và AOP

Project đã tích hợp:

- `@Before`: log tên method controller được gọi
- `@AfterReturning`: log kết quả trả về của service
- `@Around`: đo thời gian thực thi method controller
- Controller log INFO khi có request
- Service log WARN khi không tìm thấy nhân viên
- Service / GlobalExceptionHandler log ERROR khi có lỗi không mong muốn

## 10. Postman Collection

Import file sau vào Postman:

```text
postman/EmployeeManagement.postman_collection.json
```

Collection gồm đủ các request kiểm thử:

1. GET all employees
2. GET employee by id - success
3. GET employee by id - not found
4. POST create employee
5. PUT update employee - success
6. PUT update employee - not found
7. DELETE employee - success
8. DELETE employee - not found
9. POST create employee - validation error

## 11. Gợi ý đặt tên repository

```text
HCM-K24-CNTT2_LeHuuNhatHao_MiniProjectEmployeeManagement
```
