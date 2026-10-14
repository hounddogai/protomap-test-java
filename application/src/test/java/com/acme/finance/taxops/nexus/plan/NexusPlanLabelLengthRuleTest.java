package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NexusPlanLabelLengthRule rule = new NexusPlanLabelLengthRule(64);
        NexusPlan item = NexusPlans.newNexusPlan("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
