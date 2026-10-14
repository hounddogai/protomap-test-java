package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionOverrideLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        TieredPlanVersionOverrideLocaleLengthRule rule = new TieredPlanVersionOverrideLocaleLengthRule(80);
        TieredPlanVersionOverride item = TieredPlanVersionOverrides.newTieredPlanVersionOverride("x", "y");
        item.setLocale("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
