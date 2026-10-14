package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRatingBatchLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        BatchedRatingBatchLedgerCodeLengthRule rule = new BatchedRatingBatchLedgerCodeLengthRule(32);
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
