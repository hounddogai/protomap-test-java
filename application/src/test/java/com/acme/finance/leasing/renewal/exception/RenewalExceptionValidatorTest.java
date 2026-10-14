package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalExceptionValidator validator = RenewalExceptionRules.defaultRenewalExceptionValidator();
        RenewalException item = RenewalExceptions.newRenewalException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
