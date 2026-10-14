package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseEstimateBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        WeightedPeriodCloseEstimateBatchSizeRangeRule rule = new WeightedPeriodCloseEstimateBatchSizeRangeRule(32, 86400);
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
