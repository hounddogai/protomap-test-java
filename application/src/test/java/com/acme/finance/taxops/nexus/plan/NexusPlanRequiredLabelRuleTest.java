package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusPlanRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        NexusPlanRequiredLabelRule rule = new NexusPlanRequiredLabelRule("nexus plan needs this field");
        NexusPlan item = NexusPlans.newNexusPlan("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
