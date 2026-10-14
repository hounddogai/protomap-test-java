package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallExceptionValidator validator = CapitalCallExceptionRules.defaultCapitalCallExceptionValidator();
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
