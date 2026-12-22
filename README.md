# Cloudblitz Java Three-Tier Docker Compose Project

A classroom mini project with:
- Frontend: Nginx + HTML/CSS/JavaScript
- Backend: Java 17 + Spring Boot + Maven
- Database: MySQL 8.4
- Orchestration: Docker Compose

## Architecture

Browser :8080 -> Nginx frontend -> Spring Boot backend:8081 -> MySQL:3306

Only port 8080 is published to the EC2 host. Backend and database are reachable
inside the Compose network by service names `backend` and `db`.

## Run locally or on Amazon Linux 2023

Install Docker Engine and the Docker Compose plugin first. Then, from this folder:

```bash
docker compose config
docker compose up -d --build
docker compose ps
docker compose logs -f
```

Open `http://SERVER_PUBLIC_IP:8080` in a browser. Allow inbound TCP 8080 in the
EC2 security group, preferably only from your own public IP.

Test the API from the server:

```bash
curl http://localhost:8080/api/status
curl http://localhost:8080/api/health
```

## Useful commands

```bash
docker compose ps
docker compose logs -f backend
docker compose logs -f db
docker compose restart
docker compose down
```

`docker compose down -v` deletes the database volume and all persisted MySQL data.
Use it only when you intentionally want to reset the database.

## Demo credentials

The database credentials in `docker-compose.yml` are for classroom demonstration
only. Do not use them for a public production deployment. Use secrets or a secure
secret manager for real deployments.

## Notes

- The backend image is built with a multi-stage Dockerfile.
- MySQL health check gates backend startup.
- Spring Boot runs `schema.sql` to create and seed the visitors table.
- Nginx proxies `/api/` to `backend:8081`.
