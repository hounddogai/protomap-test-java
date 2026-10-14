package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalNexusEstimateCodeLengthRule rule = new GlobalNexusEstimateCodeLengthRule(16);
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
