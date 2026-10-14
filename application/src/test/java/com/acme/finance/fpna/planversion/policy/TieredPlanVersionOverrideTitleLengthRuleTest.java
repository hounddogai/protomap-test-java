package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionOverrideTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredPlanVersionOverrideTitleLengthRule rule = new TieredPlanVersionOverrideTitleLengthRule(1000);
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
