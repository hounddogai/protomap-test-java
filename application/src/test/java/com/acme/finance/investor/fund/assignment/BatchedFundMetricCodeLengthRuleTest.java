package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFundMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedFundMetricCodeLengthRule rule = new BatchedFundMetricCodeLengthRule(16);
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
