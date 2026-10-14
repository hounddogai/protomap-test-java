package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusEstimateRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        GlobalNexusEstimateRequiredRegionRule rule = new GlobalNexusEstimateRequiredRegionRule("global nexus estimate needs a value");
        GlobalNexusEstimate item = GlobalNexusEstimates.newGlobalNexusEstimate("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
