package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMetricScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AllocationMetricScoreRangeRule rule = new AllocationMetricScoreRangeRule(1.5, 1320.0);
        AllocationMetric item = AllocationMetrics.newAllocationMetric("x", "y");
        item.setScore(1321.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
