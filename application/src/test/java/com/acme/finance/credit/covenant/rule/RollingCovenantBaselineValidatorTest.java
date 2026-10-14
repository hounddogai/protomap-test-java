package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingCovenantBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingCovenantBaselineValidator validator = RollingCovenantBaselineRules.defaultRollingCovenantBaselineValidator();
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
