package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFundMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedFundMetricNameLengthRule rule = new BatchedFundMetricNameLengthRule(3600);
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
