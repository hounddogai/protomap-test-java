package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredPlanVersionThresholdCodeLengthRule rule = new TieredPlanVersionThresholdCodeLengthRule(120);
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
