package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        BatchedWithholdingEstimateUpdatedAtRangeRule rule = new BatchedWithholdingEstimateUpdatedAtRangeRule(64, 80);
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("x", "y");
        item.setUpdatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
