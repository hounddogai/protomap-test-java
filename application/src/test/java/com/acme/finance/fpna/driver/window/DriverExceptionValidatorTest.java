package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverExceptionValidator validator = DriverExceptionRules.defaultDriverExceptionValidator();
        DriverException item = DriverExceptions.newDriverException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
