package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedPaymentScheduleBatchRequiredCodeRule rule = new BatchedPaymentScheduleBatchRequiredCodeRule("batched payment schedule batch needs a value");
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
