package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TieredPlanVersionRuleLabelLengthRule rule = new TieredPlanVersionRuleLabelLengthRule(86400);
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
