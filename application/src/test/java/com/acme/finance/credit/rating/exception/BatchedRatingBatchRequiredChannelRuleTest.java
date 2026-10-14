package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRatingBatchRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        BatchedRatingBatchRequiredChannelRule rule = new BatchedRatingBatchRequiredChannelRule("batched rating batch needs this field");
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
