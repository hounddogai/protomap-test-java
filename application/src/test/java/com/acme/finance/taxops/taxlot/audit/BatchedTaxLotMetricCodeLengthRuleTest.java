package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTaxLotMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedTaxLotMetricCodeLengthRule rule = new BatchedTaxLotMetricCodeLengthRule(16);
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
