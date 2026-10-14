package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        DefaultNexusAdjustmentUnitLengthRule rule = new DefaultNexusAdjustmentUnitLengthRule(120);
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
