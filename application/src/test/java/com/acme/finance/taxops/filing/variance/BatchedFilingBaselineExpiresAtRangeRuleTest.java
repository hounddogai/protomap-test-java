package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedFilingBaselineExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        BatchedFilingBaselineExpiresAtRangeRule rule = new BatchedFilingBaselineExpiresAtRangeRule(80, 255);
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
