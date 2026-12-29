# Books Backend

REST API for managing books, built with Java 21, Spring Boot, Spring Data JPA and MySQL.

## Run

    export DB_PASSWORD=your_mysql_password
    ./mvnw spring-boot:run

`DB_USERNAME` defaults to `root`. The `bookstore` database is created if it does not exist.

## Endpoints

| Method | Path | Purpose |
|---|---|---|
| POST | /books | Add a book |
| GET | /books | List all books |
| GET | /books/{id} | Get one book |
| PUT | /books/{id} | Update a book |
| DELETE | /books/{id} | Delete a book |
| GET | /books/search?title= | Exact title search |
| GET | /books/search/contains?title= | Partial, case-insensitive search |
| GET | /books/pagination?page=0&size=3 | Paged list |

## Sample request body

    {"title": "Clean Code", "author": "Robert C. Martin", "qty": 5, "price": 499.0}
