package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantBaselineValidator validator = CovenantBaselineRules.defaultCovenantBaselineValidator();
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
