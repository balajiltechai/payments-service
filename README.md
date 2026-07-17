# payments-service

Sample payments microservice used to demonstrate **AI-agent-driven modernization**.

> **Baseline:** Spring Boot **2.7.14** on **Java 11**, using the now-removed
> `javax.*` namespace and `WebSecurityConfigurerAdapter`. This repo is intentionally
> on a legacy stack so the Modernization Agent has something real to upgrade.

## What it does
A small REST API for payments backed by JPA/H2:

| Method | Path | Description |
|--------|------|-------------|
| `GET`  | `/api/payments`      | list payments |
| `GET`  | `/api/payments/{id}` | get one payment |
| `POST` | `/api/payments`      | create a payment |

## Build
```bash
mvn clean verify
```
CI (GitHub Actions) builds and tests every push and pull request on JDK 17.

## The agentic upgrade
The **Modernization Agent** clones this repo and raises a pull request that:
- bumps `spring-boot-starter-parent` **2.7.14 → 3.3.x** and Java **11 → 17**
- migrates `javax.*` → `jakarta.*`
- replaces `WebSecurityConfigurerAdapter` with a `SecurityFilterChain` bean

CI then proves the upgrade builds and all tests pass — before a human merges.
