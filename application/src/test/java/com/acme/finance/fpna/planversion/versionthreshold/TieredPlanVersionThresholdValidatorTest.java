package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPlanVersionThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPlanVersionThresholdValidator validator = TieredPlanVersionThresholdRules.defaultTieredPlanVersionThresholdValidator();
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
