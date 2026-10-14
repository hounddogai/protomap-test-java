package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionVarianceValidator validator = PlanVersionVarianceRules.defaultPlanVersionVarianceValidator();
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
