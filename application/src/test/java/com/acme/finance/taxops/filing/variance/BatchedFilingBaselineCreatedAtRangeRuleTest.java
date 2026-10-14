package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedFilingBaselineCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        BatchedFilingBaselineCreatedAtRangeRule rule = new BatchedFilingBaselineCreatedAtRangeRule(16, 3600);
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
