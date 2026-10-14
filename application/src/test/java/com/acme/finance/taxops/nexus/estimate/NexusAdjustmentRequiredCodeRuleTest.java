package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusAdjustmentRequiredCodeRule rule = new NexusAdjustmentRequiredCodeRule("nexus adjustment needs this field");
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
