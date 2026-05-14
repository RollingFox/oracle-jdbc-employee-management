# 🏢 Oracle DB & JDBC 기반 사원 관리 시스템

## 소개
Java JDBC를 활용하여 Oracle DB(HR 스키마)와 연동하고, 복잡한 비즈니스 로직을 SQL 쿼리로 직접 해결한 사원/부서 관리 시스템 구현
다중 테이블 조인과 서브쿼리를 활용

## 기술 스택
- **Database:** Oracle DB
- **Language:** Java (JDBC)
- **Tool:** SQL Developer, Eclipse

## 핵심 구현 기능

**1. 다중 테이블 JOIN 및 복잡한 조건 검색**
- `EMPLOYEES`, `DEPARTMENTS`, `LOCATIONS`, `COUNTRIES` 등 4개의 테이블을 `INNER JOIN`하여 국가별/부서별 사원 정보를 추출하고 총급여를 기준으로 정렬하는 쿼리 작성.
- 이름 일부, 특정 문자, 부서명 등 다양한 조건에 따른 동적 검색 기능 구현.

**2. 인라인 뷰(Inline View) 및 집합 연산자(UNION ALL)**
- 단순 조회를 넘어, 특정 부서 내에서 '가장 급여가 적은 3명'과 '가장 급여가 많은 3명'을 동시에 추출하기 위해 서브쿼리, `ROWNUM`, `UNION ALL`을 복합적으로 활용한 쿼리 설계 및 튜닝.

**3. 안정적인 DDL/DML 수행**
- 테스트의 안정성을 위해 원본 테이블을 보존하고 `CREATE TABLE AS SELECT` 문으로 백업 테이블(copy)을 생성하여 실습 환경 구축.
- 사원 정보 수정(급여, 부서 이동, 연락처 등)을 위한 `UPDATE` 및 `INSERT`, `DELETE` 구현.

**4. JDBC 자원 관리 및 예외 처리**
- `Connection`, `Statement`, `ResultSet` 객체를 생성하여 DB와 통신하고, `try-catch-finally` 구문을 통해 예외 발생 여부와 관계없이 네트워크 및 DB 자원을 안전하게 해제(`disconnect()`)하도록 아키텍처 설계.