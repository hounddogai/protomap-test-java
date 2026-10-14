package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusPlanCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        NexusPlanCreatedAtRangeRule rule = new NexusPlanCreatedAtRangeRule(32, 255);
        NexusPlan item = NexusPlans.newNexusPlan("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
