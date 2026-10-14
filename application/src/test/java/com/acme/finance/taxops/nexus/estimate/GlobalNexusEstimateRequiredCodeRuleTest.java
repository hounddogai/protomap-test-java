package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalNexusEstimateRequiredCodeRule rule = new GlobalNexusEstimateRequiredCodeRule("global nexus estimate needs a value");
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
