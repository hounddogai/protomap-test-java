package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNexusThresholdTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultNexusThresholdTitleLengthRule rule = new DefaultNexusThresholdTitleLengthRule(80);
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
