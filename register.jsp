<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>User Registration - HealthCare Access</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <style>
        body {
            background: linear-gradient(135deg, #e8f7ff, #f8fbff);
            min-height: 100vh;
        }

        .register-container {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .register-card {
            width: 100%;
            max-width: 500px;
            background: white;
            padding: 35px;
            border-radius: 18px;
            box-shadow: 0 8px 30px rgba(0,0,0,0.10);
        }

        .logo {
            font-size: 42px;
            text-align: center;
        }

        .title {
            color: #123b52;
            font-weight: bold;
        }

        .form-label {
            font-weight: 600;
        }

        .btn-register {
            width: 100%;
            padding: 12px;
            font-size: 17px;
            font-weight: bold;
        }

        .login-link {
            text-align: center;
            margin-top: 20px;
        }
    </style>
</head>

<body>

<div class="container register-container">

    <div class="register-card">

        <div class="logo">?</div>

        <h2 class="text-center title">
            Create Account
        </h2>

        <p class="text-center text-muted mb-4">
            Register for HealthCare Access
        </p>

        <!-- Registration Form -->
        <form action="RegisterServlet" method="post">

            <!-- Full Name -->
            <div class="mb-3">
                <label class="form-label">
                    Full Name
                </label>

                <input type="text"
                       name="name"
                       class="form-control"
                       placeholder="Enter your full name"
                       required>
            </div>

            <!-- Email -->
            <div class="mb-3">
                <label class="form-label">
                    Email Address
                </label>

                <input type="email"
                       name="email"
                       class="form-control"
                       placeholder="Enter your email"
                       required>
            </div>

            <!-- Phone -->
            <div class="mb-3">
                <label class="form-label">
                    Phone Number
                </label>

                <input type="tel"
                       name="phone"
                       class="form-control"
                       placeholder="Enter your phone number"
                       maxlength="15"
                       required>
            </div>

            <!-- Password -->
            <div class="mb-3">
                <label class="form-label">
                    Password
                </label>

                <input type="password"
                       name="password"
                       class="form-control"
                       placeholder="Create a password"
                       required>
            </div>

            <!-- Confirm Password -->
            <div class="mb-4">
                <label class="form-label">
                    Confirm Password
                </label>

                <input type="password"
                       name="confirmPassword"
                       class="form-control"
                       placeholder="Confirm your password"
                       required>
            </div>

            <!-- Register Button -->
            <button type="submit"
                    class="btn btn-primary btn-register">
                Create Account
            </button>

        </form>

        <div class="login-link">
            Already have an account?
            <a href="login.jsp">
                Login
            </a>
        </div>

        <div class="text-center mt-3">
            <a href="index.html" class="text-decoration-none">
                ? Back to Home
            </a>
        </div>

    </div>

</div>

</body>
</html>