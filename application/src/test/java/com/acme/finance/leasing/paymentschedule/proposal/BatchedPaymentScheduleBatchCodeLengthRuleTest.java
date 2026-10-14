package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedPaymentScheduleBatchCodeLengthRule rule = new BatchedPaymentScheduleBatchCodeLengthRule(86400);
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
