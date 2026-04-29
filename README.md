🔐 Spring Security with BCrypt Password Encoding

In the main branch, BCrypt password encoding is implemented using Spring Security.
Spring Security provides built-in support for BCrypt, so we do not need any extra configuration for password encoding.

However, we still need to create a Security Configuration class to manage API access rules.

⚙️ What is implemented
Passwords are encrypted using BCryptPasswordEncoder (Spring Security default support)
No custom encryption library is used
Security is enabled for the application
Specific endpoints are allowed for public access
🚪 Security Configuration

We must explicitly allow endpoints that should be accessible without authentication (for example, register API used in Postman).

Example:

.requestMatchers("/auth/register").permitAll()

This ensures:

/auth/register → Public access (for user registration)
Other endpoints → Secured by default
