package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleBatchRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        BatchedPaymentScheduleBatchRequiredPhoneRule rule = new BatchedPaymentScheduleBatchRequiredPhoneRule("batched payment schedule batch needs an entry");
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
