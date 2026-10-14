package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleBatchRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        PaymentScheduleBatchRequiredUnitRule rule = new PaymentScheduleBatchRequiredUnitRule("payment schedule batch needs this field");
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
