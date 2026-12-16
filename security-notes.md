# AutoLoc — Spring Security Notes

### 1. Why must `/api/admin/**` be declared before `/api/**`?
Spring Security evaluates `requestMatchers` rules sequentially from top to bottom and applies the **first matching rule**. Because `/api/**` is broader and also matches `/api/admin/report`, placing `/api/**` first would allow any `USER` account to access admin-only endpoints.

### 2. Difference between `401 Unauthorized` and `403 Forbidden`
* **401 Unauthorized (Authentication failure):** The request lacks valid authentication credentials (e.g., an anonymous user calling `/api/hello`).
* **403 Forbidden (Authorization failure):** The user is authenticated (`student`), but their role (`USER`) does not have permission to access the requested resource (`ADMIN`-only endpoint).

### 3. Why encode passwords with BCrypt instead of plain text?
BCrypt is a one-way adaptive cryptographic hashing algorithm with built-in random salting. If credentials are exposed, attackers cannot reverse the hashes to recover the plain-text passwords, and random salting prevents rainbow-table attacks.

### 4. Why are in-memory users suitable for this exercise but not production?
In-memory users are hardcoded in source code, require recompiling and restarting the server to add or update accounts, and cannot scale across multiple running application instances.

### 5. What is needed to load users and roles from MySQL?
1. A JPA `User` entity (with username, BCrypt-encoded password, and roles) mapped to a MySQL table, along with a Spring Data JPA `UserRepository`.
2. A custom `UserDetailsService` implementation (replacing `InMemoryUserDetailsManager`) that queries MySQL via `UserRepository` and returns a Spring Security `UserDetails` object.
