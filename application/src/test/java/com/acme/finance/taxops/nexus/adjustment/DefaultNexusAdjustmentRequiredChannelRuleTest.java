package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        DefaultNexusAdjustmentRequiredChannelRule rule = new DefaultNexusAdjustmentRequiredChannelRule("default nexus adjustment needs a value");
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
