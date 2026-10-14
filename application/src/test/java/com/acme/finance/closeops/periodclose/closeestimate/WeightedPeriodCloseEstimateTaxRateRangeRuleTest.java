package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseEstimateTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        WeightedPeriodCloseEstimateTaxRateRangeRule rule = new WeightedPeriodCloseEstimateTaxRateRangeRule(3.8, 2615.3);
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("x", "y");
        item.setTaxRate(2616.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
