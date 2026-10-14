package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusPlanRequiredCodeRule rule = new NexusPlanRequiredCodeRule("nexus plan needs this field");
        NexusPlan item = NexusPlans.newNexusPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
