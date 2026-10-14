package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusAdjustmentChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        NexusAdjustmentChannelLengthRule rule = new NexusAdjustmentChannelLengthRule(120);
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("x", "y");
        item.setChannel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
