package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DefaultNexusAdjustmentRequiredNameRule rule = new DefaultNexusAdjustmentRequiredNameRule("default nexus adjustment needs an entry");
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
