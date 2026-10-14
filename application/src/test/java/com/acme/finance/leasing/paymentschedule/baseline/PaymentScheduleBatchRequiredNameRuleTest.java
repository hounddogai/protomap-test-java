package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PaymentScheduleBatchRequiredNameRule rule = new PaymentScheduleBatchRequiredNameRule("payment schedule batch needs a value");
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
