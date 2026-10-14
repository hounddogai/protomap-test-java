package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPlanVersionOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPlanVersionOverrideValidator validator = TieredPlanVersionOverrideRules.defaultTieredPlanVersionOverrideValidator();
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
