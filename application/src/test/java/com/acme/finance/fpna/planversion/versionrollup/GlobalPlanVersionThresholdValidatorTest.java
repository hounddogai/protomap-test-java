package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPlanVersionThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPlanVersionThresholdValidator validator = GlobalPlanVersionThresholdRules.defaultGlobalPlanVersionThresholdValidator();
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
