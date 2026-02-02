# 🛒 Shop Modular Monolith

Java 21 기반의 **모듈러 모놀리스 아키텍처**로 구현하는 쇼핑몰 학습 프로젝트입니다.  
모놀리스의 단순함을 유지하면서도, **모듈 경계 / 의존성 규칙 / 도메인 이벤트**를 통해  
마이크로서비스로 확장 가능한 구조를 목표로 합니다.

---

## 🎯 프로젝트 목표

- **Modular Monolith 아키텍처 학습**
- Gradle 멀티모듈 기반 **모듈 경계 강제**
- ArchUnit을 이용한 **패키지/순환 의존성 차단**
- Docker 기반 **PostgreSQL 개발 환경**
- 추후 MSA로 분리 가능한 구조 설계

---

## 🧱 아키텍처 개요

- 단일 애플리케이션(단일 배포)
- 내부는 **도메인별 모듈**로 강하게 분리
- 모듈 간 직접 참조 최소화
- 이벤트 기반 통신을 통한 결합도 감소

---

## 🛠️ 기술 스택

### Backend
- **Java 21**
- **Spring Boot 4.x**
- **Gradle 9.x (Multi Module)**
- **Spring Data JPA**
- **Spring Security (Session 기반 로그인 -> 추후 소셜 로그인까지 추가)**

### Architecture / Quality
- **Modular Monolith**
- **ArchUnit** (순환 의존성 / 패키지 규칙 검증)
- **Gradle Dependency Rule** (모듈 간 참조 방향 강제)

### Database
- **PostgreSQL 16**
- **Docker / docker-compose**
- **Colima (macOS)**

---
