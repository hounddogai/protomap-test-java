package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleCycleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PaymentScheduleCycleRequiredTitleRule rule = new PaymentScheduleCycleRequiredTitleRule("payment schedule cycle needs this field");
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
