package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusBaselineTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        NexusBaselineTitleLengthRule rule = new NexusBaselineTitleLengthRule(86400);
        NexusBaseline item = NexusBaselines.newNexusBaseline("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
