package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        BatchedWithholdingEstimateCapacityRangeRule rule = new BatchedWithholdingEstimateCapacityRangeRule(32, 255);
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
