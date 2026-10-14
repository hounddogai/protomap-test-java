package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFundMetricRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        BatchedFundMetricRequiredCategoryRule rule = new BatchedFundMetricRequiredCategoryRule("batched fund metric needs a value");
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
