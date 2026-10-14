package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DefaultNexusAdjustmentNameLengthRule rule = new DefaultNexusAdjustmentNameLengthRule(1000);
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
