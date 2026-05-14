package jdbc_system;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class jdbc_employee_management {

	// ORACLE JDBC Driver
	String DB_DRV = "oracle.jdbc.driver.OracleDriver";
	// DB 연결정보
	String DB_IP   = "localhost";
	String DB_PORT = "1521";
	String DB_SVCNAME  = "XEPDB1"; // DB service name
	String DB_ID   = "HR";    // 접속할 사용자 ID
	String DB_PWD  = "password"; // 접속할 사용자 password
	String DB_URL  = "jdbc:oracle:thin:@" + DB_IP + ":" + DB_PORT + "/" + DB_SVCNAME; 
	
	Connection conn = null;  // DB 접속
	Statement  stmt = null;  // SQL Statement
	ResultSet  rs = null;    // SQL 실행 결과
	
	
	// main 함수
	public static void main(String[] args) 
	{/*
		jdbc_employee_management test = new jdbc_employee_management();
		test.connect();*/
		
		/*
		System.out.println("\n### Before Insertion - All Jobs ###");
		test.executeSelect(false);
		
		
		System.out.println("\n### Before Insertion - CP_EN Job ###");
		test.executeSelect(true);
		test.executeInsert();
		
		System.out.println("\n### After Insertion ###");
		test.executeSelect(true);
		test.executeDelete();
		
		System.out.println("\n### After Deletion ###");
		test.executeSelect(true);
		*/


		
		//test.CreateJobs_Copy(); //jobs 테이블로부터 jobs_copy 생성
		

		
		//1번 
		Question1();
		
		/*Question2();*/ //2번, 테이블 복사
		
		//3번
		Question3();
		
		//4번
		Question4();
		
		//5번
		Question5();
		
	}
	
	// DB 접속
	public void connect()
	{
		try
		{
			System.out.println("======================================");
			System.out.println("DB_DRV : " + DB_DRV);
			System.out.println("DB_URL : " + DB_URL);
			System.out.println("DB_ID : " + DB_ID);
			System.out.println("DB_PWD : " + DB_PWD);
			System.out.println("--------------------------------------");
			Class.forName(DB_DRV);
			conn = DriverManager.getConnection(DB_URL, DB_ID, DB_PWD);
			System.out.println("Connection Success");
			System.out.println("======================================");
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
		}
	}
	
	// DB 접속 종료
	public void disconnect()
	{
		try
		{
			if (rs != null) rs.close();
			if (stmt != null) stmt.close();
			if (conn != null) conn.close();
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
		}
		finally
		{
			if (rs != null) try { rs.close(); } catch(Exception e) {}
			if (stmt != null) try { stmt.close(); } catch(Exception e) {}
			if (conn != null) try { conn.close(); } catch(Exception e) {}
		}
	}
	
	// SQL Select 문 수행
	public void executeSelect(boolean condFlag)
	{
		if (conn == null) return;
		try 
		{
			String strSQL = "select job_id, job_title, min_salary from jobs" +
					(condFlag ? " where job_id = 'CP_EN'":"");
			stmt = conn.createStatement();
			rs = stmt.executeQuery(strSQL);
			System.out.println();
			System.out.println("=========================================");
			System.out.println("SQL : " + strSQL);
			System.out.println("-----------------------------------------");
			if (!rs.next())
				System.out.println("no tuples in the table");
			else
			{
				do
				{
					System.out.println("job_id : " + rs.getString(1));
					System.out.println("job_title : " + rs.getString(2));			
					System.out.println("min_salary : " + rs.getInt(3));			
					System.out.println("-------------------------------------");
				} while (rs.next());
			}
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
			disconnect();
		}
	}
	
	// SQL Insert 문 수행
	public void executeInsert()
	{
		if (conn == null) return;
		try
		{
			String strSQL = "insert into jobs values('CP_EN', 'Computer Engineer', 20000, 60000)";
			stmt = conn.createStatement();
			rs = stmt.executeQuery(strSQL);
			System.out.println();
			System.out.println("=====================================");
			System.out.println("SQL : " + strSQL);
			System.out.println("-------------------------------------");
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
			disconnect();
		}		
	}
	
	// SQL Delete 문 수행
	public void executeDelete()
	{
		if (conn == null) return;
		try
		{
			String strSQL = "delete from jobs where job_title = 'Computer Engineer'";
			stmt = conn.createStatement();
			rs = stmt.executeQuery(strSQL);
			System.out.println();
			System.out.println("=====================================");
			System.out.println("SQL : " + strSQL);
			System.out.println("-------------------------------------");
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
			disconnect();
		}		
	}
	
	public void CreateJobs_Copy() {
		if (conn == null) return;
		try
		{
			String strSQL = "create table jobs_copy as select * from jobs";
			stmt = conn.createStatement();
			rs = stmt.executeQuery(strSQL);
			System.out.println();
			System.out.println("=====================================");
			System.out.println("SQL : " + strSQL);
			System.out.println("copy 테이블 생성 성공");
			System.out.println("-------------------------------------");
			
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
			disconnect();
		}
	}
	
	// SQL Select 문 수행
		public void executeSelect2(boolean condFlag)
		{
			if (conn == null) return;
			try 
			{
				String strSQL = "select job_id, job_title, min_salary from jobs_copy" +
						(condFlag ? " where job_id = 'CP_EN'":"");
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("job_id : " + rs.getString(1));
						System.out.println("job_title : " + rs.getString(2));			
						System.out.println("min_salary : " + rs.getInt(3));			
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
		}
		
		// SQL Insert 문 수행
		public void executeInsert2()
		{
			if (conn == null) return;
			try
			{
				String strSQL = "insert into jobs_copy values('CP_EN', 'Computer Engineer', 20000, 60000)";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-------------------------------------");
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}		
		}
		
		// SQL Delete 문 수행
		public void executeDelete2()
		{
			if (conn == null) return;
			try
			{
				String strSQL = "delete from jobs_copy where job_title = 'Computer Engineer'";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-------------------------------------");
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}		
		}
		
		public void executeUpdate2()
		{
			if (conn == null) return;
			try
			{
				String strSQL = "update jobs_copy set max_salary = max_salary + 500 where job_title like '%Marketing%'";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-------------------------------------");
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}		
		}
		
		public void CreateEmployees_Copy() {
			if (conn == null) return;
			try
			{
				String strSQL = "create table employees_copy as select * from employees";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("copy 테이블 생성 성공");
				System.out.println("-------------------------------------");
				
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
		}

		public void CreateDepartments_Copy() {
			if (conn == null) return;
			try
			{
				String strSQL = "create table departments_copy as select * from departments";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("copy 테이블 생성 성공");
				System.out.println("-------------------------------------");
				
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
		}
		
		public void CreateLocations_Copy() {
			if (conn == null) return;
			try
			{
				String strSQL = "create table locations_copy as select * from locations";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("jobs_copy 테이블 생성 성공");
				System.out.println("-------------------------------------");
				
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
		}
		
		public void CreateCountries_Copy() {
			if (conn == null) return;
			try
			{
				String strSQL = "create table countries_copy as select * from countries";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("jobs_copy 테이블 생성 성공");
				System.out.println("-------------------------------------");
				
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
		}
		
		public void executeSelect3(boolean condFlag)
		{
			if (conn == null) return;
			try 
			{
				String strSQL = "select country_name "
						+ "from employees_copy e "
						+ "inner join departments_copy d on (e.department_id = d.department_id) "
						+ "inner join locations_copy l on(d.location_id = l.location_id) "
						+ "inner join countries_copy c on(l.country_id = c.country_id) "
						+ "group by country_name "
						+ "order by sum(salary)" 
						+
						(condFlag ? " where job_id = 'CP_EN'":"");
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("country_name : " + rs.getString(1));		
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
		}
		
		
		public void executeSelect4(boolean condFlag)
		{
			if (conn == null) return;
			try 
			{
				String strSQL = "select * "
						+ "from(select department_name, country_name"
						+ " from employees_copy e"
						+ " inner join departments_copy d on e.department_id = d.department_id"
						+ " inner join locations_copy l on d.location_id = l.location_id"
						+ " inner join countries_copy c on l.country_id = c.country_id"
						+ " where salary > 10000"
						+ " group by department_name, country_name"
						+ " order by sum(salary) desc)" +
						(condFlag ? " where rownum<=2":"");
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("department_id : " + rs.getString(1));
						System.out.println("country_name : " + rs.getString(2));				
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
		}
		
		
		public void function1() {
			Scanner sc = new Scanner(System.in);
			System.out.println("first name 입력: ");
			String word = sc.nextLine();
			
			if (conn == null) {sc.close(); return;}
			try 
			{
				String strSQL = "select employee_id, first_name, last_name from employees_copy"
						+ " where first_name =" + "'" + word + "'";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("employee_id : " + rs.getInt(1));
						System.out.println("first_name : " + rs.getString(2));
						System.out.println("last_name : " + rs.getString(3));
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc.close();
		}
		
		
		public void function2() {
			Scanner sc = new Scanner(System.in);
			System.out.println("last name 입력: ");
			String word = sc.nextLine();
			
			if (conn == null) {sc.close(); return;}
			try 
			{
				String strSQL = "select employee_id, first_name, last_name from employees_copy"
						+ " where last_name = " + "'" + word + "'";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("employee_id : " + rs.getInt(1));
						System.out.println("first_name : " + rs.getString(2));
						System.out.println("last_name : " + rs.getString(3));
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc.close();
		}
		
		
		public void function3() {
			Scanner sc = new Scanner(System.in);
			System.out.println("문자 입력: ");
			String word = sc.nextLine();
			
			if (conn == null) {sc.close(); return;}
			try 
			{
				String strSQL = "select employee_id, first_name, last_name from employees_copy"
						+ " where first_name like " + "'%" + word + "%'" 
						+ " or" + " last_name like " + "'%" + word + "%'";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("employee_id : " + rs.getInt(1));
						System.out.println("first_name : " + rs.getString(2));
						System.out.println("last_name : " + rs.getString(3));
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc.close();
		}
		
		
		public void function4() {
			Scanner sc = new Scanner(System.in);
			System.out.println("부서 이름 입력: ");
			String word = sc.nextLine();
			
			if (conn == null) {sc.close(); return;}
			try 
			{
				String strSQL = "select employee_id, first_name, last_name from employees_copy"
				+ " where department_name = " + "'" + word + "'";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("employee_id : " + rs.getInt(1));
						System.out.println("first_name : " + rs.getString(2));
						System.out.println("last_name : " + rs.getString(3));
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc.close();
		}
		
		
		public void function5() {
			Scanner sc = new Scanner(System.in);
			System.out.println("부서 이름 입력: ");
			String word = sc.nextLine();
			
			if (conn == null) {sc.close(); return;}
			try 
			{
				String strSQL = "select employee_id, first_name, last_name "
						+ "from (select *"
						+ " from employees_copy e"
						+ " inner join departments_copy d"
						+ " on e.department_id = d.department_id"
						+ " where department_name = " + "'" + word + "'"
						+ " order by salary desc)"
						+ " where rownum <= 3 union all"
						+ " select employee_id, first_name, last_name "
						+ " from (select *"
						+ " from employees_copy e"
						+ " inner join departments_copy d"
						+ " on e.department_id = d.department_id"
						+ " where department_name = " + "'" + word + "'"
						+ " order by salary asc)"
						+ " where rownum <= 3 ";
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=========================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-----------------------------------------");
				if (!rs.next())
					System.out.println("no tuples in the table");
				else
				{
					do
					{
						System.out.println("employee_id : " + rs.getInt(1));
						System.out.println("first_name : " + rs.getString(2));
						System.out.println("last_name : " + rs.getString(3));
						System.out.println("-------------------------------------");
					} while (rs.next());
				}
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc.close();
		}
		
		
		public void function6() {
			
			Scanner sc1 = new Scanner(System.in);
			System.out.print("사원번호를 입력하세요: ");
			int eid = sc1.nextInt();
			
			Scanner sc2 = new Scanner(System.in);
			System.out.print("사원의 새 봉급을 입력하세요: ");
			int sal = sc2.nextInt();
			
			
			if (conn == null) {sc1.close(); sc2.close(); return;}
			try
			{
				String strSQL = "update employees_copy set salary = " + sal + " where employee_id = " + eid;
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-------------------------------------");
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc1.close();
			sc2.close();
		}
		
		
		public void function7() {
			Scanner sc1 = new Scanner(System.in);
			System.out.print("사원번호를 입력하세요: ");
			int eid = sc1.nextInt();
			
			Scanner sc2 = new Scanner(System.in);
			System.out.print("사원의 새로운 부서 번호를 입력하세요: ");
			String did = sc2.nextLine();
			
			
			if (conn == null) {sc1.close(); sc2.close(); return;}
			try
			{
				String strSQL = "update employees_copy set department_id = " + "'" + did + "'" + " where employee_id = " + eid;
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-------------------------------------");
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc1.close();
			sc2.close();
		}
		
		
		public void function8() {
			Scanner sc1 = new Scanner(System.in);
			System.out.print("사원번호를 입력하세요: ");
			int eid = sc1.nextInt();
			
			Scanner sc2 = new Scanner(System.in);
			System.out.print("사원의 새로운 폰 번호를 입력하세요: ");
			String ph = sc2.nextLine();
			
			
			if (conn == null) {sc1.close(); sc2.close(); return;}
			try
			{
				String strSQL = "update employees_copy set salary = " + "'" + ph + "'" + " where employee_id = " + eid;
				stmt = conn.createStatement();
				rs = stmt.executeQuery(strSQL);
				System.out.println();
				System.out.println("=====================================");
				System.out.println("SQL : " + strSQL);
				System.out.println("-------------------------------------");
			}
			catch (Exception ex)
			{
				ex.printStackTrace();
				disconnect();
			}
			sc1.close();
			sc2.close();
		}
		
		
		
		public static void Question1() {
			jdbc_employee_management test = new jdbc_employee_management();
			test.connect();
			
			System.out.println("\n### Before Insertion - All Jobs_Copy ###");
			test.executeSelect2(false);
			
			
			System.out.println("\n### Before Insertion - CP_EN Job ###");
			test.executeSelect(true);
			test.executeInsert2();
			
			System.out.println("\n### After Insertion ###");
			test.executeSelect2(true);
			test.executeDelete2();
			
			System.out.println("\n### After Deletion ###");
			test.executeSelect2(true);
			
			test.executeUpdate2();
			test.executeSelect2(false);
			
			test.disconnect();
		}
		
		public static void Question2() {
			jdbc_employee_management test = new jdbc_employee_management();
			test.connect();
			
			
			test.CreateEmployees_Copy();
			test.CreateDepartments_Copy();
			test.CreateLocations_Copy();
			test.CreateCountries_Copy();
			
			
			test.disconnect();
		}
		
		public static void Question3() {
			jdbc_employee_management test = new jdbc_employee_management();
			test.connect();
			
			test.executeSelect3(false);
			
			test.disconnect();
		}
		
		public static void Question4() {
			jdbc_employee_management test = new jdbc_employee_management();
			test.connect();
			
			test.executeSelect4(true);
			
			test.disconnect();
		}
		
		public static void Question5() {
			jdbc_employee_management test = new jdbc_employee_management();
			test.connect();
			
			Scanner sc = new Scanner(System.in);
			System.out.println("1~8번을 입력하십시오. ");
			System.out.println("1. First name을 통한 사원 조회");
			System.out.println("2. Last name을 통한 사원 조회");
			System.out.println("3. 이름에 특정 문자가 포함된 사원 조회");
			System.out.println("4. 부서의 이름을 기준으로 부서 소속의 사원 조회");
			System.out.println("5. 특정 부서에서 가장 적은 급여의 사원 3명과 가장 많은 급여의 3명 조회");
			System.out.println("6. 사원의 SALARY를 변경하는 기능");
			System.out.println("7. 사원의 부서 이동");
			System.out.println("8. 사원의 휴대폰 번호 수정");
			int num = sc.nextInt();
			
			switch(num) {
			case 1:
				test.function1();
				break;
				
			case 2:
				test.function2();
				break;
				
			case 3:
				test.function3();
				break;
				
			case 4:
				test.function4();
				break;
			
			case 5:
				test.function5();
				break;
				
			case 6:
				test.function6();
				break;
				
			case 7:
				test.function7();
				break;
				
			case 8:
				test.function8();
				break;
			
			default:
				System.out.println("1~8번만 입력하시오. ");
				break;
			}
			sc.close();
			test.disconnect();
		}

}

