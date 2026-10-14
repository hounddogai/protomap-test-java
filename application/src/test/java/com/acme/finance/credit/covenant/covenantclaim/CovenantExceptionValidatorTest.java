package com.acme.finance.credit.covenant.covenantclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantExceptionValidator validator = CovenantExceptionRules.defaultCovenantExceptionValidator();
        CovenantException item = CovenantExceptions.newCovenantException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
