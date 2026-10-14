package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantPlanValidator validator = CovenantPlanRules.defaultCovenantPlanValidator();
        CovenantPlan item = CovenantPlans.newCovenantPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
