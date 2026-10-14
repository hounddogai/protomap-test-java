package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionThresholdAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        GlobalPlanVersionThresholdAttemptsRangeRule rule = new GlobalPlanVersionThresholdAttemptsRangeRule(120, 1000);
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
