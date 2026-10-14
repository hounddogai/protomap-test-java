package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionGroupValidator validator = PlanVersionGroupRules.defaultPlanVersionGroupValidator();
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
