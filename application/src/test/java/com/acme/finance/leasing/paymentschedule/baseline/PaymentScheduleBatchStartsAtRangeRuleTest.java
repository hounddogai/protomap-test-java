package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleBatchStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PaymentScheduleBatchStartsAtRangeRule rule = new PaymentScheduleBatchStartsAtRangeRule(255, 1000);
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
