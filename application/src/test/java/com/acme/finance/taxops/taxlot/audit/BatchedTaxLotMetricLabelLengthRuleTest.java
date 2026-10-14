package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTaxLotMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedTaxLotMetricLabelLengthRule rule = new BatchedTaxLotMetricLabelLengthRule(80);
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
