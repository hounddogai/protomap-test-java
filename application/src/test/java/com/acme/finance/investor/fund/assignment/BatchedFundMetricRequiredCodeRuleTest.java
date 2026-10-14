package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFundMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedFundMetricRequiredCodeRule rule = new BatchedFundMetricRequiredCodeRule("batched fund metric needs an entry");
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
