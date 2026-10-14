package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationTargetRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        BatchedPerformanceObligationTargetRequiredCostCenterRule rule = new BatchedPerformanceObligationTargetRequiredCostCenterRule(
                "batched performance obligation target needs an entry");
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
