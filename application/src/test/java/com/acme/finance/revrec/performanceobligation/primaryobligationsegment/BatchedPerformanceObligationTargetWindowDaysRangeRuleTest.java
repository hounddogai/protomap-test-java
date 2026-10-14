package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationTargetWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        BatchedPerformanceObligationTargetWindowDaysRangeRule rule = new BatchedPerformanceObligationTargetWindowDaysRangeRule(64, 86400);
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
