package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalNexusEstimateTitleLengthRule rule = new GlobalNexusEstimateTitleLengthRule(120);
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
