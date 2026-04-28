STUDENT EXTRACURRICULAR ACTIVITIES MANAGEMENT BACKEND

How to use:
1. Unzip this project.
2. Open Spring Tool Suite.
3. File -> Import -> Existing Maven Projects.
4. Select this extracted folder: student-backend
5. Click Finish.
6. In MySQL Workbench, run the SQL below:

CREATE DATABASE student_activities_db;
USE student_activities_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE activities (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    category VARCHAR(50),
    event_date DATE,
    event_time TIME,
    location VARCHAR(150)
);

CREATE TABLE registrations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    activity_id INT,
    status VARCHAR(50) DEFAULT 'REGISTERED',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (activity_id) REFERENCES activities(id) ON DELETE CASCADE
);

7. Check application.properties:
   username=root
   password=root
   port=9091
8. Run DemoApplication.java as Spring Boot App.
9. Test URLs:
   GET  http://localhost:9091/api/activities
   POST http://localhost:9091/api/users/register
   POST http://localhost:9091/api/users/login
   POST http://localhost:9091/api/activities
   POST http://localhost:9091/api/registrations

Registration POST JSON body:
{
  "userId": 1,
  "activityId": 1
}
