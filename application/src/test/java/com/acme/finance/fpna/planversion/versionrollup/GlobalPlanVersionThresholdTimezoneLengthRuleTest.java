package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionThresholdTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        GlobalPlanVersionThresholdTimezoneLengthRule rule = new GlobalPlanVersionThresholdTimezoneLengthRule(16);
        GlobalPlanVersionThreshold item = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
