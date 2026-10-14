package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusPlanCodeLengthRule rule = new NexusPlanCodeLengthRule(64);
        NexusPlan item = NexusPlans.newNexusPlan("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
