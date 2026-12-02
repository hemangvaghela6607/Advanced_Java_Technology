<!-- ======================================================================= -->
<!--                       HERO BANNER & DYNAMIC HEADER                      -->
<!-- ======================================================================= -->
<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0F172A,50:1E3A8A,100:EA580C&height=210&section=header&text=Advanced%20Java%20Technology&fontSize=42&fontColor=FFFFFF&fontAlignY=38&desc=Enterprise%20Java%20%E2%80%A2%20JDBC%20%E2%80%A2%20Servlets%20%E2%80%A2%20JSP%20%E2%80%A2%20Hibernate%20%E2%80%A2%20Spring%20Boot%20%E2%80%A2%20Cloud&descSize=16&descAlignY=62&animation=fadeIn" width="100%" alt="Advanced Java Technology Banner"/>

<br/>

<a href="https://git.io/typing-svg">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=19&pause=1000&color=38BDF8&center=true&vCenter=true&width=720&lines=14+Hands-On+Enterprise+Java+Practicals;Full-Stack+Tuition+Fee+Management+System+(Live+on+Railway);JSP+%2B+Servlets+%2B+Hibernate+ORM+%2B+Spring+Boot+%2B+Supabase" alt="Typing SVG" />
</a>

<br/>

[![Live Demo](https://img.shields.io/badge/LIVE_PROJECT-Railway_Cloud-0B0D0E?style=for-the-badge&logo=railway&logoColor=white)](https://tuition-fee-web-production.up.railway.app)
[![GitHub Repo Size](https://img.shields.io/github/repo-size/hemangvaghela6607/Advanced_Java_Technology?style=for-the-badge&color=1D4ED8&logo=github)](https://github.com/hemangvaghela6607/Advanced_Java_Technology)
[![Last Commit](https://img.shields.io/github/last-commit/hemangvaghela6607/Advanced_Java_Technology?style=for-the-badge&color=059669&logo=git&logoColor=white)](https://github.com/hemangvaghela6607/Advanced_Java_Technology/commits/main)
[![University](https://img.shields.io/badge/Marwadi_University-CSE_Dept-EA580C?style=for-the-badge&logo=academia&logoColor=white)](#-author)

<br/>

[Architecture](#-final-project-architecture) •
[Live Cloud Project](#-featured-capstone--tuition-fee-management-system) •
[Learning Roadmap](#-ajt-14-lab-progression-matrix) •
[Tech Radar](#-technology-stack) •
[Quick Start](#-quick-start-guide)

</div>

---

> [!IMPORTANT]
> **Live Production Deployment:** The capstone **Tuition Fee Payment Management System** is containerized with **Docker (Tomcat 9)**, backed by **Supabase PostgreSQL 17**, and deployed live at **[tuition-fee-web-production.up.railway.app](https://tuition-fee-web-production.up.railway.app)**.

---

## 🎯 Repository Blueprint (Bento Overview)

<table>
  <tr>
    <td width="50%" valign="top">
      <h3>🏆 Capstone Web + Desktop System</h3>
      <p><b>Tuition Fee Payment Management System</b> — A multi-tiered Java Enterprise portal + Java Swing receipt utility deployed in the cloud.</p>
      <ul>
        <li><b>11 MVC Servlets</b> + <code>AuthFilter</code> session guard</li>
        <li><b>Admin & Student Portals</b> built with JSP & JSTL</li>
        <li><b>Dual Persistence:</b> JDBC + Hibernate <code>5.6.15.Final</code></li>
        <li><b>Spring Core <code>5.3.31</code></b> IoC & Dependency Injection</li>
        <li><b>Swing Companion:</b> <code>FeeReceiptViewer.java</code></li>
      </ul>
      <a href="./AJT_Final_Project_Tuition_Fee_Payment_Management_System"><code>📂 Explore Capstone →</code></a>
    </td>
    <td width="50%" valign="top">
      <h3>🧪 14 Progressive Lab Practicals</h3>
      <p>Complete <b>AJT Lab Suite</b> spanning core database connectivity up to modern Spring Boot web apps.</p>
      <ul>
        <li><b>Labs 1–4:</b> JDBC CRUD, Stored Procedures & Swing GUI</li>
        <li><b>Labs 5–7:</b> Servlets, <code>HttpSession</code> & Error Handling</li>
        <li><b>Labs 8–10:</b> JSP Calculators & JSTL (Core/Fn/Fmt/XML)</li>
        <li><b>Labs 11 & 13:</b> Hibernate Annotations & Book Issue App</li>
        <li><b>Labs 12 & 14:</b> Spring XML DI & Spring Boot <code>3.5.6</code></li>
      </ul>
      <a href="./Precticals"><code>📂 Explore Practicals →</code></a>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <h3>📖 Official Docs & Viva Prep</h3>
      <p>Everything needed for lab evaluation, architecture walkthroughs, and academic review.</p>
      <ul>
        <li><a href="./Precticals/AJT_LabManual_And_Index.pdf"><code>AJT_LabManual_And_Index.pdf</code></a> — Official Lab Manual</li>
        <li><a href="./AJT_Final_Project_Tuition_Fee_Payment_Management_System/VIVA_GUIDE.md"><code>VIVA_GUIDE.md</code></a> — Project Viva Q&A Guide</li>
        <li><a href="./AJT_Final_Project_Tuition_Fee_Payment_Management_System/README.html"><code>README.html</code></a> — Interactive HTML Docs</li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h3>🗄️ Schemas, Drivers & Containers</h3>
      <p>Ready-to-run database scripts, drivers, and container definitions included in the repo.</p>
      <ul>
        <li><b>MySQL Schema:</b> <code>tuition_fee_management.sql</code></li>
        <li><b>Supabase Postgres:</b> <code>tuition_fee_management_postgres.sql</code></li>
        <li><b>JDBC Driver:</b> <code>mysql-connector-j-9.7.0.jar</code></li>
        <li><b>Docker Build:</b> Multi-stage Maven → Tomcat 9 <code>Dockerfile</code></li>
      </ul>
    </td>
  </tr>
</table>

---

## 🏗️ Final Project Architecture

```mermaid
flowchart LR
    subgraph Client["🖥️ Client Tier"]
        Browser["Web Browser (JSP / CSS / JS)"]
        Swing["Java Swing App (FeeReceiptViewer)"]
    end

    subgraph Web["🌐 Web & Security Tier (Tomcat 9)"]
        Filter["AuthFilter"]
        Servlets["11 MVC Servlets (Login, Admin, Student, Payment, Receipt)"]
        JSP["JSP + JSTL Views (Admin & Student Portals)"]
    end

    subgraph Business["⚙️ Business & DI Tier"]
        Spring["Spring Core 5.3.31 (applicationContext.xml)"]
        Services["Service Layer (User, Student, Course, Fee, Payment)"]
    end

    subgraph Data["🗄️ Persistence & Cloud DB"]
        DAO["DAO Layer (JDBC & Hibernate 5.6.15.Final)"]
        DB[("Supabase PostgreSQL 17 / Local MySQL")]
    end

    Browser --> Filter --> Servlets --> Services
    Servlets --> JSP
    Spring -.-> Services
    Services --> DAO --> DB
    Swing --> DAO
```

---

## 🏆 Featured Capstone — `Tuition Fee Payment Management System`

<div align="left">

[![Live App](https://img.shields.io/badge/▶_Open_Live_App-tuition--fee--web--production.up.railway.app-0EA5E9?style=flat-square&logo=googlechrome&logoColor=white)](https://tuition-fee-web-production.up.railway.app)
[![Dockerfile](https://img.shields.io/badge/Docker-Maven_3.9_+_Tomcat_9-2496ED?style=flat-square&logo=docker&logoColor=white)](./AJT_Final_Project_Tuition_Fee_Payment_Management_System/Dockerfile)
[![Maven](https://img.shields.io/badge/Packaging-WAR_(ROOT.war)-C71A36?style=flat-square&logo=apachemaven&logoColor=white)](./AJT_Final_Project_Tuition_Fee_Payment_Management_System/pom.xml)

</div>

### 📂 Complete Module Breakdown

<details open>
<summary><strong>1. Backend Java Packages (<code>com.tuitionfee.*</code>)</strong></summary>

| Layer | Package | Classes Included |
| :--- | :--- | :--- |
| **Models** | `com.tuitionfee.model` | `User`, `Student`, `Course`, `FeeAssignment`, `Payment` |
| **Data Access** | `com.tuitionfee.dao` | `UserDAO`, `StudentDAO`, `CourseDAO`, `FeeAssignmentDAO`, `PaymentDAO` + `*Impl` |
| **Services** | `com.tuitionfee.service` | `UserService`, `StudentService`, `CourseService`, `FeeService`, `PaymentService` |
| **Servlets** | `com.tuitionfee.servlet` | `LoginServlet`, `RegisterServlet`, `LogoutServlet`, `AdminDashboardServlet`, `AdminReportServlet`, `StudentDashboardServlet`, `StudentServlet`, `CourseServlet`, `FeeAssignmentServlet`, `PaymentServlet`, `ReceiptServlet` |
| **Security & Errors** | `com.tuitionfee.filter` / `exception` | `AuthFilter`, `AppException`, `InvalidPaymentException` |
| **Utilities & GUI** | `com.tuitionfee.util` / `swing` | `DBConnection`, `HibernateUtil`, `SpringContextHelper`, `FeeReceiptViewer` |

</details>

<details>
<summary><strong>2. Frontend JSP Views (<code>src/main/webapp/</code>)</strong></summary>

- **Admin Portal (`admin/`):** `dashboard.jsp`, `students.jsp`, `student-form.jsp`, `courses.jsp`, `fee-assignments.jsp`, `payments.jsp`, `reports.jsp`
- **Student Portal (`student/`):** `dashboard.jsp`, `fee-details.jsp`, `payment-form.jsp`, `payment-history.jsp`, `receipt.jsp`
- **Public & Shared:** `index.jsp`, `login.jsp`, `register.jsp`, `error.jsp`, `common/header.jsp`, `common/footer.jsp`, `common/alert.jsp`, `css/style.css`, `js/validation.js`

</details>

---

## 🧭 AJT 14-Lab Progression Matrix

```mermaid
flowchart LR
    A["1–4: JDBC & Swing"] --> B["5–7: Servlets & Sessions"]
    B --> C["8–10: JSP & JSTL"]
    C --> D["11 & 13: Hibernate ORM"]
    D --> E["12 & 14: Spring & Spring Boot"]
    E --> F["Capstone: Cloud Java EE App"]
```

### Phase 1 — JDBC Connectivity & Java Swing (`1_TO_4_pera/` & `Hemang_EV1_94/`)

| # | Module | What It Demonstrates | Core APIs |
| :-: | :--- | :--- | :--- |
| **1A** | [`Pra1_A.java`](./Precticals/1_TO_4_pera/src/newpackage/Pra1_A.java) | Query & display employee records from MySQL `ev_1.emp` | `DriverManager`, `Statement`, `ResultSet` |
| **1B** | [`Pra1_B.java`](./Precticals/1_TO_4_pera/src/newpackage/Pra1_B.java) | Interactive console insert into `emp` table | `PreparedStatement`, `Scanner` |
| **2A** | [`Pra2_A.java`](./Precticals/1_TO_4_pera/src/newpackage/Pra2_A.java) | Invoke MySQL stored procedure `CALL getcity(?, ?)` | `CallableStatement`, `Types.VARCHAR` |
| **3A** | [`Par3_A.java`](./Precticals/1_TO_4_pera/src/newpackage/Par3_A.java) | Desktop date picker with live property change listener | `JFrame`, `JCalendar` |
| **4** | [`Pra4.java`](./Precticals/1_TO_4_pera/src/newpackage/Pra4.java) | Desktop **Student Registration Form** saving to MySQL `stud` | Swing (`JTextField`, `JComboBox`, `JRadioButton`) + JDBC |
| **★** | [`Hemang_EV1_94/`](./Precticals/Hemang_EV1_94) | Maven-structured JDBC employee table query exercise | Apache Maven, JDBC |

---

### Phase 2 — Servlets, Sessions, JSP & JSTL (`para_5/` – `pera_10/`)

| # | Module | What It Demonstrates | Core APIs |
| :-: | :--- | :--- | :--- |
| **5** | [`para_5/`](./Precticals/para_5) | Session-based login flow forwarding to profile | `HttpSession`, `RequestDispatcher` |
| **6** | [`para_6/`](./Precticals/para_6) | Database-verified authentication (`ev1_94.users`) | `@WebServlet("/LoginServlet")`, JDBC, `HttpSession` |
| **7** | [`para_7/`](./Precticals/para_7) | Servlet login with validation exceptions & custom handler | `@WebServlet("/login")`, `ErrorHandlerServlet` |
| **8** | [`para_8/`](./Precticals/para_8) | Arithmetic Calculator (*Add, Sub, Mul, Div*) with error page | JSP Scriptlets, `errorPage="error.jsp"` |
| **9** | [`pera_9/`](./Precticals/pera_9) | JSTL Core (`c:`) & String Function (`fn:`) demonstrations | JSTL `core` & `functions` taglibs |
| **10** | [`pera_10/`](./Precticals/pera_10) | JSTL Formatting (`FmtTags.jsp`) & XML parsing (`books.xml`) | JSTL `fmt` & `x` (`<x:parse>`, `<x:forEach>`) |

---

### Phase 3 — Hibernate ORM, Spring Core & Spring Boot (`pera_11` – `pera_14`)

<table>
  <tr>
    <td width="50%" valign="top">
      <h4>🐘 Hibernate & ORM Track</h4>
      <ul>
        <li>
          <b>Why ORM?</b> — <a href="./Precticals/Hibernate_demo_Student"><code>Hibernate_demo_Student/</code></a><br/>
          <sub>Manual <code>ResultSet</code> → Object mapping in <code>StudentDAO</code> (<code>college_db</code>).</sub>
        </li>
        <li>
          <b>Lab 11</b> — <a href="./Precticals/pera_11_employee-hibernate-annotation"><code>pera_11_employee-hibernate-annotation/</code></a><br/>
          <sub>Maven + Hibernate <code>5.6.15.Final</code> + MySQL <code>8.4.0</code> JPA/Hibernate annotations (<code>Employee</code>).</sub>
        </li>
        <li>
          <b>Lab 13</b> — <a href="./Precticals/pera_13_BookIssueManagement"><code>pera_13_BookIssueManagement/</code></a><br/>
          <sub><b>Book Issue Management System</b> (<code>Book</code>, <code>Student</code>, <code>BookIssue</code>) — 3-book limit, stock check, returns & overdue reports.</sub>
        </li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h4>🍃 Spring & Spring Boot Track</h4>
      <ul>
        <li>
          <b>Core DI</b> — <a href="./Precticals/DependencyInjection"><code>DependencyInjection/</code></a><br/>
          <sub>Plain Java Dependency Injection fundamentals.</sub>
        </li>
        <li>
          <b>Lab 12</b> — <a href="./Precticals/pera_12_spring-di-simple"><code>pera_12_spring-di-simple/</code></a><br/>
          <sub><b>Spring Core XML DI</b> — Constructor injection (<code>Address</code>) & Setter injection (<code>Course</code>) via <code>applicationContext.xml</code>.</sub>
        </li>
        <li>
          <b>Lab 14</b> — <a href="./Precticals/pera_14_Complaint_Management"><code>pera_14_Complaint_Management/</code></a><br/>
          <sub><b>Complaint Management System</b> built with <b>Spring Boot <code>3.5.6</code></b>, Java 17 & Thymeleaf (register, filter pending, update status & priority).</sub>
        </li>
      </ul>
    </td>
  </tr>
</table>

---

## 🛠️ Technology Stack

<div align="center">

| Category | Tools & Versions |
| :--- | :--- |
| **Languages** | Java (`JDK 8`, `JDK 11`, `JDK 17`), SQL, HTML5, CSS3, JavaScript, XML |
| **Web & Enterprise** | Servlets (`4.0.1`), JSP (`2.3.3`), JSTL (`1.2`), Java Swing |
| **Frameworks** | Spring Framework (`5.3.31`), Spring Boot (`3.5.6`) + Thymeleaf, Hibernate ORM (`5.6.15.Final`) |
| **Databases** | PostgreSQL `17` (Supabase `42.7.3` driver), MySQL (`8.4.0` / `9.7.0` Connector/J) |
| **Build & Deployment** | Apache Maven (`3.9`), Ant (`NetBeans`), Apache Tomcat `9`, Docker, Railway |

</div>

---

## ⚡ Quick Start Guide

### 1. Clone the Repository
```bash
git clone https://github.com/hemangvaghela6607/Advanced_Java_Technology.git
cd Advanced_Java_Technology
```

### 2. Run Any Practical

<details>
<summary><strong>Option A — Maven Practicals (Labs 11, 12, 13, 14 & Final Project)</strong></summary>

```bash
# Example: Run Practical 14 (Spring Boot Complaint Management)
cd Precticals/pera_14_Complaint_Management
mvn spring-boot:run
# Visit http://localhost:8080
```

```bash
# Example: Build the Final Project WAR
cd AJT_Final_Project_Tuition_Fee_Payment_Management_System
mvn clean package
```

</details>

<details>
<summary><strong>Option B — Ant / NetBeans Projects (Labs 1–10)</strong></summary>

1. Open **Apache NetBeans IDE** → **File > Open Project**.
2. Select any project folder under `Precticals/` (e.g., `1_TO_4_pera`, `para_5`–`pera_10`).
3. Attach **Apache Tomcat 9** (for web practicals) and [`mysql-connector-j-9.7.0.jar`](./Precticals/mysql-connector-j-9.7.0.jar) where MySQL is used.
4. Click **Clean and Build**, then **Run**.

</details>

---

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:EA580C,50:1E3A8A,100:0F172A&height=110&section=footer" width="100%" alt="Footer Wave"/>

**Crafted by [Hemang Vaghela](https://github.com/hemangvaghela6607)**  
*B.Tech Computer Science & Engineering • Marwadi University*

</div>
