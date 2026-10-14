package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        GlobalNexusEstimateNameLengthRule rule = new GlobalNexusEstimateNameLengthRule(64);
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
