package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPoolTierLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalPoolTierLabelLengthRule rule = new GlobalPoolTierLabelLengthRule(3600);
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
