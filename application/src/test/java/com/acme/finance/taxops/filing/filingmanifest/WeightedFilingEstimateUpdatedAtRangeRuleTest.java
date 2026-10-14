package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFilingEstimateUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        WeightedFilingEstimateUpdatedAtRangeRule rule = new WeightedFilingEstimateUpdatedAtRangeRule(32, 255);
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
