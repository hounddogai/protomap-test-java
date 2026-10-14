package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusEstimateCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        NexusEstimateCategoryLengthRule rule = new NexusEstimateCategoryLengthRule(255);
        NexusEstimate item = NexusEstimates.newNexusEstimate("x", "y");
        item.setCategory("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
