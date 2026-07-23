# API Test Automation Framework

A REST API test automation framework built with **REST Assured**, **TestNG**, and **Maven**, with a **GitHub Actions CI pipeline** that runs the full suite automatically on every push.

Tested against [reqres.in](https://reqres.in), a public mock REST API, covering the full CRUD lifecycle for the `/users` resource.

## What this covers

| Method | Endpoint | Scenario |
|--------|----------|----------|
| GET | `/users` | Paginated list retrieval, response structure validation |
| GET | `/users/{id}` | Single resource fetch, field-level assertions, response time check |
| GET | `/users/9999` | Edge case: non-existent resource returns 404 |
| POST | `/users` | Resource creation with valid payload |
| POST | `/users` | Edge case: empty payload behavior |
| PUT | `/users/{id}` | Resource update, field-level verification |
| DELETE | `/users/{id}` | Resource deletion, 204 verification |

## Tech stack

- **Java 11**
- **REST Assured 5.4** — API request/response handling and fluent assertions
- **TestNG** — test execution, suite management, parallel class execution
- **Maven** — dependency management and build lifecycle
- **GitHub Actions** — CI pipeline that runs the suite on every push/PR to `main`

## Setup: API key required

reqres.in now requires a free personal API key on every request (their previous no-auth mode was retired).

1. Sign up for a free key at https://reqres.in
2. Set it as an environment variable — **never hardcode it in source or commit it to Git**:
   - macOS/Linux: `export REQRES_API_KEY=your_key_here`
   - Windows (PowerShell): `$env:REQRES_API_KEY="your_key_here"`
   - **Eclipse:** Run → Run Configurations → your TestNG config → Environment tab → add `REQRES_API_KEY`

## Running locally

```bash
mvn clean test
```

Test reports are generated under `target/surefire-reports/`.

## CI/CD

Every push to `main` triggers `.github/workflows/test.yml`, which:
1. Checks out the code
2. Sets up JDK 11
3. Runs the full Maven test suite, injecting the API key from a GitHub Actions secret (`REQRES_API_KEY`) rather than a hardcoded value
4. Uploads the Surefire report as a build artifact

**Before pushing:** add your key as a repo secret at `Settings → Secrets and variables → Actions → New repository secret`, named `REQRES_API_KEY`.

This means test results are verified automatically on every commit, without manual triggering, and no credentials are ever exposed in the codebase.

## AI-assisted test design

An AI coding assistant was used during development to help brainstorm additional edge cases (e.g., the empty-payload POST scenario and the non-existent-user 404 case) beyond the initial happy-path coverage, and to review assertion completeness. This reflects a growing practice in QA of using AI tools to accelerate and broaden test case design rather than relying solely on manual case-by-case authoring.

## Possible next steps

- Add JSON schema validation for stricter contract testing
- Parameterize test data via a DDT-style external data source (CSV/JSON)
- Add Allure or ExtentReports for richer HTML reporting
