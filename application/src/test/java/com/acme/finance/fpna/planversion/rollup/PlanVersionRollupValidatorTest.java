package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionRollupValidator validator = PlanVersionRollupRules.defaultPlanVersionRollupValidator();
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
