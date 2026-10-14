package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationTargetTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        BatchedPerformanceObligationTargetTaxRateRangeRule rule = new BatchedPerformanceObligationTargetTaxRateRangeRule(5.5, 4154.4);
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("x", "y");
        item.setTaxRate(4155.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
