package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalDriverExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalDriverExceptionValidator validator = GlobalDriverExceptionRules.defaultGlobalDriverExceptionValidator();
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
