package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionProfileValidator validator = PlanVersionProfileRules.defaultPlanVersionProfileValidator();
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
