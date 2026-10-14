package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PaymentScheduleBatchRequiredCodeRule rule = new PaymentScheduleBatchRequiredCodeRule("payment schedule batch needs this field");
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
