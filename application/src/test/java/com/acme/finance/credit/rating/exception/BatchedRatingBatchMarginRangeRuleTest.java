package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRatingBatchMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        BatchedRatingBatchMarginRangeRule rule = new BatchedRatingBatchMarginRangeRule(6.0, 4835.9);
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("x", "y");
        item.setMargin(4837.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
