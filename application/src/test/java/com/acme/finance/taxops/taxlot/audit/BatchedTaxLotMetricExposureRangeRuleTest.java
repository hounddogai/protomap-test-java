package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxLotMetricExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        BatchedTaxLotMetricExposureRangeRule rule = new BatchedTaxLotMetricExposureRangeRule(1.9, 4124.3);
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("x", "y");
        item.setExposure(4125.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
