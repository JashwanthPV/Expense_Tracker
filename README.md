# Pennywise — Personal Expense Tracker

Day 02 of building and shipping one project every day. Pennywise is a personal finance dashboard for recording income and expenses, organizing them by category, and viewing monthly spending.

## Stack

- React + Vite + Recharts
- Java 17+ + Spring Boot 3
- Two microservices: `category-service` and `transaction-service`
- H2 file databases

## Run locally

Open three terminals from the `expense-tracker` folder.

### Category service

```bash
..\mvnw.cmd -f category-service\pom.xml spring-boot:run
```

Runs on `http://localhost:8082` and seeds starter categories.

### Transaction service

```bash
..\mvnw.cmd -f transaction-service\pom.xml spring-boot:run
```

Runs on `http://localhost:8083`.

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5174`.

## API endpoints

Category service: `GET /api/categories`, `POST /api/categories`, `DELETE /api/categories/{id}`

Transaction service: `GET /api/transactions`, `POST /api/transactions`, `PUT /api/transactions/{id}`, `DELETE /api/transactions/{id}`

## Next steps

- Add authentication and user-specific accounts
- Add budgets and savings goals
- Add an API gateway
- Move both services to PostgreSQL with Docker Compose
