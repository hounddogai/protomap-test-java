package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusEstimateRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        GlobalNexusEstimateRegionLengthRule rule = new GlobalNexusEstimateRegionLengthRule(16);
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("x", "y");
        item.setRegion("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
