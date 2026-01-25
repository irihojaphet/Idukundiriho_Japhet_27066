# Java Servlets: A Complete Teaching Guide
**Duration:** 4 Hours | **Target:** Beginners to Intermediate

---

## Table of Contents
1. [Introduction](#introduction)
2. [Servlet Basics](#servlet-basics)
3. [Servlet Lifecycle](#servlet-lifecycle)
4. [ServletRequest](#servletrequest)
5. [RequestDispatcher](#requestdispatcher)
6. [Handling Flow & State](#handling-flow--state)
7. [Filters](#filters)
8. [sendRedirect](#sendredirect)
9. [Sessions](#sessions)
10. [Cookies](#cookies)

---

## Introduction

A **Servlet** is a Java program that runs on a web server and handles client requests/responses. It's the server-side counterpart to client-side scripts.

### Key Features:
- Platform independent
- Efficient (uses threading)
- Secure
- Part of Java EE framework

---

## Environment Setup

### Prerequisites

#### 1. **Install JDK 17 or 21**

**Download JDK:**
- Visit [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
- Download JDK 17 or JDK 21 (LTS versions recommended)

**Verify Installation:**
```bash
java -version
# Should show: java version "17.x.x" or "21.x.x"

javac -version
# Should show: javac 17.x.x or 21.x.x
```

**Set JAVA_HOME (if needed):**

*macOS/Linux:*
```bash
# Add to ~/.zshrc or ~/.bash_profile
export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH
```

*Windows:*
```
System Properties → Environment Variables → New
Variable name: JAVA_HOME
Variable value: C:\Program Files\Java\jdk-17
```

#### 2. **Install Visual Studio Code**

**Download:**
- Visit [https://code.visualstudio.com/](https://code.visualstudio.com/)
- Download and install for your OS

#### 3. **Install Required VSCode Extensions**

Open VSCode and install these extensions:

1. **Extension Pack for Java** (Microsoft)
   - Includes: Language Support, Debugger, Test Runner, Maven, Project Manager
   
2. **Tomcat for Java** (Wei Shen)
   - Manage Tomcat servers directly from VSCode
   
3. **Community Server Connectors** (Red Hat) - *Alternative to Tomcat for Java*

**Install via Command Palette:**
```
Ctrl+Shift+P (Windows/Linux) or Cmd+Shift+P (macOS)
→ "Extensions: Install Extensions"
→ Search for "Extension Pack for Java"
```

Or install via terminal:
```bash
code --install-extension vscjava.vscode-java-pack
code --install-extension adashen.vscode-tomcat
```

#### 4. **Install Apache Tomcat**

**Download:**
- Visit [https://tomcat.apache.org/](https://tomcat.apache.org/)
- Download **Tomcat 10.x** or **Tomcat 9.x** (zip/tar.gz version)

**Extract:**
- Unzip to a location like `C:\apache-tomcat-10.1.x` (Windows) or `/opt/tomcat` (Linux/macOS)

**Configure in VSCode:**
1. Open Command Palette (`Cmd+Shift+P` / `Ctrl+Shift+P`)
2. Type: "Tomcat: Add Tomcat Server"
3. Browse to Tomcat installation directory
4. Server will appear in "TOMCAT SERVERS" sidebar

**Verify Tomcat:**
```bash
cd /path/to/tomcat/bin
./catalina.sh run    # macOS/Linux
catalina.bat run     # Windows
```
Visit `http://localhost:8080` - you should see Tomcat welcome page.

#### 5. **Install Maven (Recommended)**

**Download:**
- Visit [https://maven.apache.org/download.cgi](https://maven.apache.org/download.cgi)
- Download Binary zip/tar.gz

**Extract and Configure:**

*macOS/Linux:*
```bash
# Extract to /opt/maven
sudo tar -xzf apache-maven-3.9.x-bin.tar.gz -C /opt

# Add to ~/.zshrc or ~/.bash_profile
export MAVEN_HOME=/opt/apache-maven-3.9.x
export PATH=$MAVEN_HOME/bin:$PATH
```

*Windows:*
```
Extract to C:\apache-maven-3.9.x
Add to PATH: C:\apache-maven-3.9.x\bin
```

**Verify:**
```bash
mvn -version
```

### Create Your First Servlet Project

#### Option 1: Using Maven

**Create Project Structure:**
```bash
mvn archetype:generate -DgroupId=com.example \
    -DartifactId=servlet-demo \
    -DarchetypeArtifactId=maven-archetype-webapp \
    -DinteractiveMode=false

cd servlet-demo
```

**Update `pom.xml`:**
```xml
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>servlet-demo</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>war</packaging>
    
    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    
    <dependencies>
        <!-- Servlet API -->
        <dependency>
            <groupId>javax.servlet</groupId>
            <artifactId>javax.servlet-api</artifactId>
            <version>4.0.1</version>
            <scope>provided</scope>
        </dependency>
        
        <!-- JSP API (optional) -->
        <dependency>
            <groupId>javax.servlet.jsp</groupId>
            <artifactId>javax.servlet.jsp-api</artifactId>
            <version>2.3.3</version>
            <scope>provided</scope>
        </dependency>
    </dependencies>
    
    <build>
        <finalName>servlet-demo</finalName>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-war-plugin</artifactId>
                <version>3.3.2</version>
            </plugin>
        </plugins>
    </build>
</project>
```

**Project Structure:**
```
servlet-demo/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── HelloServlet.java
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           └── index.html
```

#### Option 2: Manual Setup in VSCode

1. **Create Project Folder:**
```bash
mkdir servlet-demo
cd servlet-demo
code .
```

2. **Create Directory Structure:**
```
servlet-demo/
├── src/
│   └── com/
│       └── example/
│           └── HelloServlet.java
├── WebContent/
│   ├── WEB-INF/
│   │   ├── web.xml
│   │   └── lib/
│   └── index.html
└── build/ (auto-generated)
```

3. **Create HelloServlet.java:**
```java
package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.*;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, 
                        HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Hello Servlet</title></head>");
        out.println("<body>");
        out.println("<h1>Hello from Servlet!</h1>");
        out.println("<p>Current time: " + new java.util.Date() + "</p>");
        out.println("</body></html>");
        
        out.close();
    }
}
```

### Build and Deploy

#### Using Maven:
```bash
# Build the WAR file
mvn clean package

# Output: target/servlet-demo.war
```

#### Deploy to Tomcat via VSCode:

1. Right-click on `servlet-demo.war` in Explorer
2. Select "Run on Tomcat Server"
3. Or manually copy to `tomcat/webapps/` directory

**Access Application:**
```
http://localhost:8080/servlet-demo/hello
```

### VSCode Settings for Java

Create `.vscode/settings.json`:
```json
{
    "java.configuration.updateBuildConfiguration": "automatic",
    "java.server.launchMode": "Standard",
    "java.compile.nullAnalysis.mode": "automatic",
    "java.configuration.runtimes": [
        {
            "name": "JavaSE-17",
            "path": "/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home",
            "default": true
        }
    ]
}
```

### Troubleshooting

**Issue: "Cannot resolve javax.servlet"**
- Ensure servlet-api dependency is in `pom.xml`
- Run `mvn clean install`
- Reload VSCode: `Cmd+Shift+P` → "Java: Clean Java Language Server Workspace"

**Issue: Tomcat won't start**
- Check if port 8080 is already in use: `lsof -i :8080` (macOS/Linux) or `netstat -ano | findstr :8080` (Windows)
- Kill the process or change Tomcat port in `conf/server.xml`

**Issue: 404 Error**
- Verify servlet URL mapping
- Check war file deployed to `tomcat/webapps/`
- Check Tomcat logs in `tomcat/logs/catalina.out`

---

## Servlet Basics

### What is a Servlet?
A servlet is a class that extends `HttpServlet` and overrides methods like `doGet()` and `doPost()`.

### Basic Servlet Structure

```java
import javax.servlet.*;
import javax.servlet.http.*;

public class HelloServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<h1>Hello, World!</h1>");
        out.close();
    }
}
```

### Web.xml Deployment Descriptor (Traditional)

```xml
<servlet>
    <servlet-name>HelloServlet</servlet-name>
    <servlet-class>com.example.HelloServlet</servlet-class>
</servlet>

<servlet-mapping>
    <servlet-name>HelloServlet</servlet-name>
    <url-pattern>/hello</url-pattern>
</servlet-mapping>
```

### Annotation-based Configuration (Modern)

```java
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().println("Hello, World!");
    }
}
```

---

## Servlet Lifecycle

A servlet goes through **three main phases**:

### 1. **Initialization Phase**
```java
@Override
public void init(ServletConfig config) throws ServletException {
    super.init(config);
    System.out.println("Servlet Initialized");
    // Load database connections, read configuration files, etc.
}
```

### 2. **Service Phase**
The servlet remains in memory and handles multiple requests via **init() → service() → doGet()/doPost()**

```java
@Override
protected void service(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    System.out.println("Service method called");
    super.service(request, response); // Calls doGet() or doPost()
}

@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    response.getWriter().println("GET request processed");
}

@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    response.getWriter().println("POST request processed");
}
```

### 3. **Destruction Phase**
```java
@Override
public void destroy() {
    System.out.println("Servlet Destroyed");
    // Close database connections, release resources, etc.
}
```

### Servlet Lifecycle Flow Diagram
```
Client Request
     ↓
[Is Servlet in Memory?] → NO → init()
     ↓ YES
  service() → doGet()/doPost()
     ↓
Send Response
     ↓
[Server Shutdown] → destroy()
```

---

## ServletRequest

`ServletRequest` (and `HttpServletRequest`) provides access to client request data.

### Common Methods

```java
@WebServlet("/request-demo")
public class RequestDemoServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Get query parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        
        // Get multiple values with same parameter name
        String[] hobbies = request.getParameterValues("hobby");
        
        // Get all parameter names
        Enumeration<String> params = request.getParameterNames();
        
        // Get request information
        String method = request.getMethod(); // GET, POST, etc.
        String contentType = request.getContentType();
        String remoteAddr = request.getRemoteAddr(); // Client IP
        int remotePort = request.getRemotePort();
        String serverName = request.getServerName();
        int serverPort = request.getServerPort();
        String requestURI = request.getRequestURI();
        String queryString = request.getQueryString();
        
        // Get headers
        String userAgent = request.getHeader("User-Agent");
        Enumeration<String> headers = request.getHeaderNames();
        
        // Output
        out.println("<h2>Request Information</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Method: " + method + "</p>");
        out.println("<p>Client IP: " + remoteAddr + "</p>");
    }
}
```

### HTML Form Example
```html
<form action="/request-demo" method="GET">
    <input type="text" name="name" placeholder="Name">
    <input type="email" name="email" placeholder="Email">
    <input type="checkbox" name="hobby" value="Reading"> Reading
    <input type="checkbox" name="hobby" value="Sports"> Sports
    <button type="submit">Submit</button>
</form>
```

---

## RequestDispatcher

`RequestDispatcher` forwards or includes requests to other resources.

### Two Methods

#### 1. **forward()** - Transfer control to another resource
```java
@WebServlet("/controller")
public class ControllerServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("login".equals(action)) {
            // Forward to login page
            RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
            dispatcher.forward(request, response);
        } else if ("profile".equals(action)) {
            // Forward to profile servlet
            RequestDispatcher dispatcher = request.getRequestDispatcher("/ProfileServlet");
            dispatcher.forward(request, response);
        }
    }
}
```

#### 2. **include()** - Include output from another resource
```java
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>");
        out.println("<h1>Dashboard</h1>");
        
        // Include header
        RequestDispatcher headerDispatcher = request.getRequestDispatcher("/header.jsp");
        headerDispatcher.include(request, response);
        
        out.println("<p>Main content here</p>");
        
        // Include footer
        RequestDispatcher footerDispatcher = request.getRequestDispatcher("/footer.jsp");
        footerDispatcher.include(request, response);
        
        out.println("</body></html>");
    }
}
```

### Key Differences
| Feature | forward() | include() |
|---------|-----------|-----------|
| **Control Transfer** | Complete | Partial |
| **URL in Browser** | Changes | Remains same |
| **Use Case** | Page transitions | Reusable components |

---

## Handling Flow & State

---

## Filters

Filters intercept requests/responses for preprocessing or postprocessing.

### Filter Lifecycle
```
Request → Filter 1 → Filter 2 → Servlet → Filter 2 → Filter 1 → Response
```

### Creating a Filter

```java
import javax.servlet.*;
import javax.servlet.http.*;

public class AuthenticationFilter implements Filter {
    
    @Override
    public void init(FilterConfig config) throws ServletException {
        System.out.println("AuthenticationFilter Initialized");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Check if user is authenticated (example)
        HttpSession session = httpRequest.getSession(false);
        boolean isAuthenticated = session != null && session.getAttribute("user") != null;
        
        if (isAuthenticated || httpRequest.getRequestURI().endsWith("login.jsp")) {
            // User is authenticated or accessing login page
            chain.doFilter(request, response); // Continue to next filter/servlet
        } else {
            // Redirect to login
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }
    
    @Override
    public void destroy() {
        System.out.println("AuthenticationFilter Destroyed");
    }
}
```

### Filter Configuration in web.xml

```xml
<filter>
    <filter-name>AuthenticationFilter</filter-name>
    <filter-class>com.example.AuthenticationFilter</filter-class>
</filter>

<filter-mapping>
    <filter-name>AuthenticationFilter</filter-name>
    <url-pattern>/*</url-pattern>
</filter-mapping>
```

### Annotation-based Configuration

```java
@WebFilter(urlPatterns = {"/*"})
public class AuthenticationFilter implements Filter {
    // Same implementation as above
}
```

### Common Use Cases for Filters
- **Authentication & Authorization**
- **Logging & Monitoring**
- **Request/Response compression**
- **Character encoding**
- **CORS headers**

```java
@WebFilter(urlPatterns = {"/*"})
public class LoggingFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        long startTime = System.currentTimeMillis();
        
        System.out.println("Request: " + httpRequest.getMethod() + " " + 
                          httpRequest.getRequestURI());
        
        chain.doFilter(request, response);
        
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("Response Time: " + duration + "ms");
    }
}
```

---

## sendRedirect

Sends HTTP redirect response (302) to client, changing the URL in the browser.

### Syntax
```java
response.sendRedirect(String location);
```

### Example 1: Simple Redirect

```java
@WebServlet("/old-page")
public class OldPageServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Redirect to new page
        response.sendRedirect(request.getContextPath() + "/new-page");
    }
}
```

### Example 2: Redirect to External Site

```java
@WebServlet("/external")
public class ExternalRedirectServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.sendRedirect("https://www.google.com");
    }
}
```

### Example 3: Login Form Validation

```java
@WebServlet("/processLogin")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Validate credentials (simplified example)
        if (isValidUser(username, password)) {
            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            
            // Redirect to dashboard
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            // Redirect back to login with error
            response.sendRedirect(request.getContextPath() + "/login?error=Invalid credentials");
        }
    }
    
    private boolean isValidUser(String username, String password) {
        return "admin".equals(username) && "password123".equals(password);
    }
}
```

### forward() vs sendRedirect()

| Feature | forward() | sendRedirect() |
|---------|-----------|---|
| **Type** | Server-side | Client-side |
| **URL** | Remains same | Changes |
| **Request Data** | Available to forwarded resource | Lost |
| **Scope** | Same server | Any server |
| **Performance** | Faster | Slightly slower |

---

## Sessions

Sessions maintain user state across multiple requests using a session ID.

### Creating and Using Sessions

```java
@WebServlet("/create-session")
public class SessionDemoServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Create session if not exists
        HttpSession session = request.getSession();
        // Or: HttpSession session = request.getSession(true);
        
        // Set session attributes
        session.setAttribute("username", "john_doe");
        session.setAttribute("loginTime", new java.util.Date());
        session.setAttribute("cart", new ArrayList<>());
        
        // Get session ID
        String sessionId = session.getId();
        
        out.println("<h2>Session Created</h2>");
        out.println("<p>Session ID: " + sessionId + "</p>");
        out.println("<p>Username: " + session.getAttribute("username") + "</p>");
    }
}
```

### Accessing Session Data

```java
@WebServlet("/access-session")
public class AccessSessionServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Get existing session (without creating new one)
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            String username = (String) session.getAttribute("username");
            out.println("<h2>Welcome, " + username + "!</h2>");
        } else {
            out.println("<h2>No session found. Please login first.</h2>");
        }
    }
}
```

### Session Configuration

```xml
<!-- web.xml -->
<session-config>
    <cookie-config>
        <max-age>1800</max-age>  <!-- 30 minutes in seconds -->
    </cookie-config>
    <tracking-mode>COOKIE</tracking-mode>
</session-config>
```

### Session Methods

```java
// Get all attributes
Enumeration<String> attrs = session.getAttributeNames();
while (attrs.hasMoreElements()) {
    String name = attrs.nextElement();
    Object value = session.getAttribute(name);
}

// Remove specific attribute
session.removeAttribute("username");

// Get session creation time
long creationTime = session.getCreationTime();

// Get last accessed time
long lastAccessedTime = session.getLastAccessedTime();

// Get session timeout
int maxInactiveInterval = session.getMaxInactiveInterval(); // in seconds

// Set session timeout
session.setMaxInactiveInterval(3600); // 1 hour

// Invalidate session
session.invalidate(); // Logout user
```

### Complete Login/Logout Example

```java
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        if (authenticate(username, password)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            session.setAttribute("loginTime", new java.util.Date());
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            response.sendRedirect(request.getContextPath() + "/login?error=true");
        }
    }
    
    private boolean authenticate(String username, String password) {
        // Check credentials against database
        return "admin".equals(username) && "pass123".equals(password);
    }
}

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate(); // Destroy session
        }
        response.sendRedirect(request.getContextPath() + "/login");
    }
}
```

---

## Cookies

Cookies store small data on the client side.

### Creating Cookies

```java
@WebServlet("/set-cookie")
public class SetCookieServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Create cookie
        Cookie cookie = new Cookie("username", "john_doe");
        
        // Set cookie properties
        cookie.setMaxAge(7 * 24 * 60 * 60); // 7 days in seconds
        cookie.setPath("/");
        cookie.setSecure(true); // Only send over HTTPS
        cookie.setHttpOnly(true); // Not accessible via JavaScript
        
        // Add cookie to response
        response.addCookie(cookie);
        
        response.getWriter().println("Cookie set successfully");
    }
}
```

### Reading Cookies

```java
@WebServlet("/get-cookie")
public class GetCookieServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        Cookie[] cookies = request.getCookies();
        
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("username".equals(cookie.getName())) {
                    out.println("<h2>Username: " + cookie.getValue() + "</h2>");
                }
            }
        } else {
            out.println("<h2>No cookies found</h2>");
        }
    }
}
```

### Deleting Cookies

```java
@WebServlet("/delete-cookie")
public class DeleteCookieServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Create cookie with same name
        Cookie cookie = new Cookie("username", "");
        cookie.setMaxAge(0); // Delete immediately
        cookie.setPath("/");
        
        response.addCookie(cookie);
        response.getWriter().println("Cookie deleted");
    }
}
```

### Cookies vs Sessions

| Feature | Cookies | Sessions |
|---------|---------|----------|
| **Storage** | Client | Server |
| **Size Limit** | ~4KB | Unlimited |
| **Security** | Less secure | More secure |
| **Performance** | Sent with every request | Server lookup |
| **Use Case** | Preferences, tracking | User authentication |

### Practical Cookie Example: "Remember Me"

```java
@WebServlet("/processLogin")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String rememberMe = request.getParameter("rememberMe");
        
        if (authenticate(username, password)) {
            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            
            // If "Remember Me" checked, create persistent cookie
            if ("on".equals(rememberMe)) {
                Cookie cookie = new Cookie("rememberUser", username);
                cookie.setMaxAge(30 * 24 * 60 * 60); // 30 days
                cookie.setSecure(true);
                response.addCookie(cookie);
            }
            
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            response.sendRedirect(request.getContextPath() + "/login?error=true");
        }
    }
    
    private boolean authenticate(String username, String password) {
        return "admin".equals(username) && "pass123".equals(password);
    }
}
```

---

## Quick Reference: Servlet Methods

### HttpServletRequest Methods
```java
request.getParameter(String name)              // Single value
request.getParameterValues(String name)        // Multiple values
request.getHeader(String name)                 // Get headerH
request.getMethod()                            // GET, POST, etc.
request.getRequestURI()                        // Request path
request.getRemoteAddr()                        // Client IP
request.getSession()                           // Get/create session
request.getCookies()                           // Get cookies
request.getServletContext()                    // Application context
```

### HttpServletResponse Methods
```java
response.setContentType(String type)           // Set MIME type
response.getWriter()                           // Get PrintWriter
response.sendRedirect(String url)              // HTTP redirect
response.addCookie(Cookie cookie)              // Add cookie
response.setStatus(int code)                   // Set HTTP status
response.getOutputStream()                     // Get binary output
response.setHeader(String name, String value)  // Set header
```

---

## Summary & Best Practices

### Key Takeaways
1. **Servlets** are Java classes that handle HTTP requests
2. **Lifecycle**: init() → service() → destroy()
3. **RequestDispatcher** for server-side control transfer (forward/include)
4. **Filters** intercept requests for preprocessing/postprocessing
5. **sendRedirect()** for client-side navigation
6. **Sessions** for server-side state (secure, unlimited size)
7. **Cookies** for client-side data (persistent, limited size)

### Best Practices
- ✅ Use annotations instead of web.xml (modern approach)
- ✅ Use sessions for authentication/sensitive data
- ✅ Use cookies for user preferences
- ✅ Always set secure and httpOnly on sensitive cookies
- ✅ Validate all user input
- ✅ Use filters for cross-cutting concerns
- ✅ Properly invalidate sessions on logout
- ✅ Set appropriate timeout values for sessions
- ✅ Use forward() for server-side transfers (faster)
- ✅ Use sendRedirect() for external redirects

---

## Sample Project Structure
```
MyServletApp/
├── src/main/java/com/example/
│   ├── HelloServlet.java
│   ├── LoginServlet.java
│   ├── AuthenticationFilter.java
│   └── filters/
│       ├── LoggingFilter.java
│       └── AuthenticationFilter.java
├── src/main/webapp/
│   ├── WEB-INF/
│   │   └── web.xml
│   ├── login.jsp
│   ├── dashboard.jsp
│   └── index.html
└── pom.xml (if using Maven)
```

---

## Maven Dependency (if needed)
```xml
<dependency>
    <groupId>javax.servlet</groupId>
    <artifactId>javax.servlet-api</artifactId>
    <version>4.0.1</version>
    <scope>provided</scope>
</dependency>
```

---

**Happy Teaching! 🎓**
