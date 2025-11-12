// Custom Exception
class InvalidInputException extends Exception {

    InvalidInputException(String message) {
        super(message);
    }

    public String toString() {
        return "InvalidInputException: cannot add 8 and 9";
    }
}

// Second Custom Exception
class CannotdividedException extends Exception {

    CannotdividedException(String message) {
        super(message);
    }

    public String toString() {
        return "CannotdividedException: cannot divide by zero";
    }
}

// Third Custom Exception
class MaxInputException extends Exception {

    MaxInputException(String message) {
        super(message);
    }

    public String toString() {
        return "MaxInputException: Input cannot be greater than 10000";
    }
}

// Calculator class
class CustomerCal {

    double add(double a, double b) throws InvalidInputException, MaxInputException {
        if (a > 10000 || b > 10000) {
            throw new MaxInputException("Input cannot be greater than 10000");
        }
        if (a == 8 || b == 9) {
            throw new InvalidInputException("Cannot input 8 or 9");
        }
        return a + b;
    }

    double sub(double a, double b) {
        return a - b;
    }

    double mul(double a, double b) throws MaxInputException {
        if (a > 10000 || b > 10000) {
            throw new MaxInputException("Input cannot be greater than 10000 for multiplication");
        }
        return a * b;
    }

    double divi(double a, double b) throws CannotdividedException {
        if (b == 0) {
            throw new CannotdividedException("Cannot divide by zero");
        }
        return a / b;
    }
}

// Main class
class Main {
    public static void main(String[] args)
            throws InvalidInputException, CannotdividedException, MaxInputException {

        CustomerCal c1 = new CustomerCal();

        c1.add(5000, 2000);       // Works fine
        c1.mul(20000, 2);         // Throws MaxInputException
        c1.divi(6, 0);            // Throws CannotdividedException
    }
}
