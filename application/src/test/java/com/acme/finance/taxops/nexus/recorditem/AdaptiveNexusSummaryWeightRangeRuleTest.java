package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        AdaptiveNexusSummaryWeightRangeRule rule = new AdaptiveNexusSummaryWeightRangeRule(3.8, 3815.8);
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("x", "y");
        item.setWeight(3817.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
