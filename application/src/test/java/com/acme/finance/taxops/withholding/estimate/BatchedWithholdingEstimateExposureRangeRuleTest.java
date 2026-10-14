package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        BatchedWithholdingEstimateExposureRangeRule rule = new BatchedWithholdingEstimateExposureRangeRule(3.0, 4580.2);
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("x", "y");
        item.setExposure(4581.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
