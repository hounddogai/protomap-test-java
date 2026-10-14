package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NexusAdjustmentLabelLengthRule rule = new NexusAdjustmentLabelLengthRule(3600);
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
