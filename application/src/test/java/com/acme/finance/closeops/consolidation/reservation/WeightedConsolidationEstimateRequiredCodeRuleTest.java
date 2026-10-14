package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedConsolidationEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedConsolidationEstimateRequiredCodeRule rule = new WeightedConsolidationEstimateRequiredCodeRule("weighted consolidation estimate needs an entry");
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
