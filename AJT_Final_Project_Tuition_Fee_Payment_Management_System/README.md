## Deployment Link

https://tuition-fee-web-production.up.railway.app/

# Tuition Fee Payment Management System
### Advanced Java Technology (AJT) Project

> **Live Deployment Link:** https://tuition-fee-web-production.up.railway.app  
> **Database:** Supabase (Managed PostgreSQL 17)  
> **Deployment Platform & Tools:** Railway, Docker, Apache Maven, Apache Tomcat 9

A complete, multi-tiered institutional fee management and billing web portal with a companion Java Swing desktop utility. Built with standard Java Enterprise components (**JSP**, **Servlets**, **JSTL/EL**), **JDBC**, **Hibernate ORM**, **Spring Framework (Core DI)**, **Java Swing**, and **PostgreSQL (Supabase)** deployed on **Apache Tomcat 9** via **Docker** on **Railway** (and runnable locally in **Apache NetBeans IDE**).

---

## Live Cloud & Deployment Stack

| Component | Tool / Platform | Details |
| :--- | :--- | :--- |
| **Live Web App** | **Railway** | Hosted at [https://tuition-fee-web-production.up.railway.app](https://tuition-fee-web-production.up.railway.app) |
| **Cloud Database** | **Supabase (PostgreSQL 17)** | Managed Postgres database (`tuition-fee-management`, region `ap-south-1`) connected via Supavisor Session Pooler (`aws-0-ap-south-1.pooler.supabase.com:5432`) with SSL |
| **Containerization** | **Docker** | Multi-stage [Dockerfile](Dockerfile) using `maven:3.9-eclipse-temurin-11` for building `TuitionFeeManagement.war` and `tomcat:9.0-jdk11-temurin` serving it as `ROOT.war` |
| **Build Tool** | **Apache Maven** | Configured in `pom.xml` with `org.postgresql:postgresql:42.7.3`, Spring Core `5.3.31`, and Hibernate `5.6.15.Final` |

---

## 1. Project Overview & Architecture

### Key Modules & Roles
1. **Admin Role**:
   - **Authentication**: Secure login/logout.
   - **Dashboard**: Real-time KPI summary (Total Students, Total Courses, Total Fees Paid, Pending Balance, Recent Payments).
   - **Student Management**: Register, view, edit, and delete student records.
   - **Course Catalog**: Manage tuition programs, duration, and fee structures.
   - **Fee Assignments**: Assign fees, set due dates, and academic periods to enrolled students.
   - **Payment Records**: Search and filter all payment transactions by course, payment status, or keyword.
   - **Financial Reports**: Course-wise collection vs. pending reconciliation with visual progress bars.

2. **Student Role**:
   - **Portal Login**: Student portal access (accounts managed by Admin).
   - **Profile & Status**: Overview of enrolled course, assigned fee, paid amount, and outstanding balance.
   - **Fee Details**: Clear itemization of fees due and academic terms.
   - **Simulated Payment Flow**: One-click "Pay Now" checkout with client and server validations, generating unique transaction references and official receipt numbers.
   - **Payment History & Receipts**: View and print electronic payment receipts (`window.print()`).

3. **Swing Desktop Utility (`FeeReceiptViewer`)**:
   - Standalone administrative desktop application built with Java Swing.
   - Connects to Supabase PostgreSQL via JDBC (`DBConnection`).
   - Fast lookup of payment records by **Receipt Number**, **Student Roll Number**, or **Student Name**.
   - Printable formatted receipt dialog.

---

## 2. Technology Implementation Highlights

| Technology | Where & How it is Implemented in this Project |
| :--- | :--- |
| **Java Servlets** | Controller layer (`LoginServlet`, `StudentServlet`, `CourseServlet`, `FeeAssignmentServlet`, `PaymentServlet`, `ReceiptServlet`, `AdminReportServlet`). Handles HTTP GET/POST, session tracking, and routing. |
| **JSP, JSTL & EL** | Presentation layer (`src/main/webapp/`). Clean, scriptlet-free templates using `<c:forEach>`, `<c:if>`, `<c:choose>`, `<fmt:formatNumber>`, and Expression Language (`${sessionScope.loggedInUser}`). |
| **JDBC** | Raw persistence in `UserDAOImpl` and `CourseDAOImpl` using `PreparedStatement` (with PostgreSQL `new String[]{"user_id"}` / `new String[]{"course_id"}` generated keys), `ResultSet`, and `DBConnection.java`. |
| **Hibernate 5 ORM** | Object-Relational Mapping for `Student`, `FeeAssignment`, and `Payment` entities using `PostgreSQL10Dialect` in `hibernate.cfg.xml` and `HibernateUtil.java`. Demonstrates `SessionFactory`, `Session`, `Transaction`, and HQL. |
| **Spring Core DI** | Inversion of Control (IoC) configured via `applicationContext.xml`. Manages and injects DAO beans into service classes (`StudentService`, `FeeService`, `PaymentService`, `CourseService`, `UserService`). |
| **Java Swing** | Desktop utility `com.tuitionfee.swing.FeeReceiptViewer` with `JTable`, search filters, and receipt viewer. |
| **Security / Filter** | `AuthFilter` intercepts `/admin/*` and `/student/*` URLs to enforce strict role-based access control. |
| **Supabase PostgreSQL** | Cloud relational schema (`users`, `courses`, `students`, `fee_assignments`, `payments`) with foreign keys, `ON DELETE CASCADE`, indexes, RLS enabled, and seed data (`database/tuition_fee_management_postgres.sql`). |
| **Railway & Docker** | Multi-stage `Dockerfile` builds the `.war` with Maven and runs it on Apache Tomcat 9, configured via `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `DB_DRIVER`, and `PORT` environment variables. |

---

## 3. Project Directory Structure

```
AJT Prj/
├── pom.xml                                   # Maven configuration (PostgreSQL JDBC, Spring, Hibernate)
├── Dockerfile                                # Multi-stage Maven + Apache Tomcat 9 container for Railway
├── .dockerignore                             # Excludes target/ and build artifacts from Docker context
├── database/
│   ├── tuition_fee_management_postgres.sql   # PostgreSQL / Supabase schema
│   └── tuition_fee_management.sql            # Original MySQL schema & demo records
├── src/
│   └── main/
│       ├── java/
│       │   └── com/tuitionfee/
│       │       ├── model/                    # JPA Entities (User, Course, Student, FeeAssignment, Payment)
│       │       ├── dao/                      # DAOs (JDBC: UserDAO, CourseDAO; Hibernate: StudentDAO, FeeDAO, PaymentDAO)
│       │       ├── service/                  # Business Services managed by Spring Core DI
│       │       ├── servlet/                  # HTTP Controllers (Servlets)
│       │       ├── filter/                   # Role-based security filter (AuthFilter)
│       │       ├── util/                     # DBConnection (JDBC + env override), HibernateUtil (+ env override), SpringContextHelper
│       │       ├── exception/                # AppException, InvalidPaymentException
│       │       └── swing/                    # Standalone Desktop Utility (FeeReceiptViewer)
│       ├── resources/
│       │   ├── db.properties                 # Supabase PostgreSQL JDBC connection properties
│       │   ├── hibernate.cfg.xml             # Hibernate ORM configuration (PostgreSQL10Dialect)
│       │   └── applicationContext.xml        # Spring Core XML Dependency Injection
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml                   # Web application descriptor
│           ├── css/
│           │   └── style.css                 # Custom styling & print layout
│           ├── js/
│           │   └── validation.js             # Client-side form validations
│           ├── common/
│           │   ├── header.jsp                # Common navbar
│           │   ├── footer.jsp                # Common footer
│           │   └── alert.jsp                 # Toast alerts
│           ├── admin/                        # Admin JSP pages (dashboard, students, courses, fee-assignments, payments, reports)
│           ├── student/                      # Student JSP pages (dashboard, fee-details, payment-form, payment-history, receipt)
│           ├── index.jsp                     # Home landing page
│           ├── login.jsp                     # Login page
│           ├── register.jsp                  # Registration redirect page
│           └── error.jsp                     # Custom error page
├── README.md                                 # Complete project & deployment documentation
└── VIVA_GUIDE.md                             # Comprehensive viva preparation & Q&A
```

---

## 4. Setup & Deployment Guide

### Option A: Live Deployment (Supabase + Railway)
- **Live URL:** [https://tuition-fee-web-production.up.railway.app](https://tuition-fee-web-production.up.railway.app)
- **Database:** Hosted on **Supabase** (PostgreSQL 17). Schema is defined in `database/tuition_fee_management_postgres.sql`.
- **Hosting:** Deployed on **Railway** using `Dockerfile` (builds `TuitionFeeManagement.war` with Maven and deploys it as `ROOT.war` on Tomcat 9).
- **Environment Variables configured on Railway:**
  - `DB_URL`: Supabase Session Pooler JDBC URL (`jdbc:postgresql://aws-0-ap-south-1.pooler.supabase.com:5432/postgres?sslmode=require`)
  - `DB_USERNAME`: Backend Postgres pooler username (`tuition_app.aekthcuqzsncubparwmv`)
  - `DB_PASSWORD`: Backend role password
  - `DB_DRIVER`: `org.postgresql.Driver`
  - `PORT`: `8080`
- To redeploy updates from the project directory using Railway CLI:
  ```bash
  railway up --detach
  ```

### Option B: Run Locally in Apache NetBeans IDE
1. Launch **Apache NetBeans IDE**.
2. Click **File** &rarr; **Open Project...** and select the `AJT Prj` folder (containing `pom.xml`).
3. Ensure **Apache Tomcat 9** is configured under **Services** &rarr; **Servers**.
4. `src/main/resources/db.properties` and `src/main/resources/hibernate.cfg.xml` are already configured to connect to the live **Supabase PostgreSQL** database (or you can override them via environment variables `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`).
5. Right-click the project &rarr; **Run** (or press **F6**) to launch locally on Tomcat.

### Step: Run the Standalone Swing Desktop Utility
The project includes a companion desktop utility for receptionists and administrators:
1. In NetBeans **Projects** window, navigate to:
   ```
   Source Packages -> com.tuitionfee.swing -> FeeReceiptViewer.java
   ```
2. Right-click on `FeeReceiptViewer.java` and click **Run File** (or press **Shift + F6**).
3. The desktop GUI connects directly to Supabase PostgreSQL via `DBConnection` and allows you to:
   - Search by **Receipt Number** (e.g., `REC-2026-0001`).
   - Search by **Student Roll Number** (e.g., `STU-2026-001`).
   - Search by **Student Name** (e.g., `Rahul`).
   - Click **View Selected Receipt** to view and print the formatted receipt card.

---

## 5. Demo User Credentials

| Role | Email | Password | Description |
| :--- | :--- | :--- | :--- |
| **Admin** | `admin@tuition.com` | `admin123` | Full administrative access to dashboard, students, courses, assignments, and reports |
| **Student** | `rahul@student.com` | `student123` | Student enrolled in Java Full Stack (Fee: ₹45,000, Paid: ₹45,000, Balance: ₹0) |
| **Student** | `priya@student.com` | `student123` | Student enrolled in Python Data Science (Fee: ₹42,000, Paid: ₹20,000, Balance: ₹22,000) |
| **Student** | `aman@student.com` | `student123` | Student enrolled in Java Full Stack (Fee: ₹45,000, Pending: ₹45,000) |
| **Student** | `sneha@student.com` | `student123` | Student enrolled in Web Development Bootcamp (Fee: ₹30,000, Pending: ₹30,000) |

---

## 6. Simulated Payment Process Flow
1. Log in as student `priya@student.com` (password: `student123`).
2. On the student dashboard, look at the **Assigned Tuition Fees** table.
3. Click the green **Pay Now** button.
4. The system presents the simulated payment confirmation checkout form showing the outstanding balance (`₹22,000.00`).
5. Choose payment method (UPI / Card / Net Banking) and click **Confirm & Pay Now**.
6. The system:
   - Validates that amount > 0 and does not exceed balance.
   - Automatically generates a unique transaction reference (e.g. `TXN-20260906-4821`).
   - Automatically generates a unique receipt number (e.g. `REC-2026-8714`).
   - Persists the payment record in **Supabase PostgreSQL** using **Hibernate ORM**.
   - Redirects directly to the printable formal electronic receipt (`receipt.jsp`).
