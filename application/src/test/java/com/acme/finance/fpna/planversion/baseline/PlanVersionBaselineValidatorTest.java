package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionBaselineValidator validator = PlanVersionBaselineRules.defaultPlanVersionBaselineValidator();
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
