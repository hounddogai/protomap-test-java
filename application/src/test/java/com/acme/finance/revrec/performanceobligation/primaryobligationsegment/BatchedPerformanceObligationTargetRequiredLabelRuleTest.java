package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedPerformanceObligationTargetRequiredLabelRule rule = new BatchedPerformanceObligationTargetRequiredLabelRule(
                "batched performance obligation target needs an entry");
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
