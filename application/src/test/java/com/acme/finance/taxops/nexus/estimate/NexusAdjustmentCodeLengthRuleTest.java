package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusAdjustmentCodeLengthRule rule = new NexusAdjustmentCodeLengthRule(86400);
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
