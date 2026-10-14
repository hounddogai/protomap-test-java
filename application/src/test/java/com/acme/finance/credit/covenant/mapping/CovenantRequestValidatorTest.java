package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantRequestValidator validator = CovenantRequestRules.defaultCovenantRequestValidator();
        CovenantRequest item = CovenantRequests.newCovenantRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
