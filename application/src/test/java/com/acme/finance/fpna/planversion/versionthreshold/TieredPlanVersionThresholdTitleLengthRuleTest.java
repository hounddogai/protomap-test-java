package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionThresholdTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredPlanVersionThresholdTitleLengthRule rule = new TieredPlanVersionThresholdTitleLengthRule(80);
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
