package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleCycleWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PaymentScheduleCycleWindowDaysRangeRule rule = new PaymentScheduleCycleWindowDaysRangeRule(16, 80);
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("x", "y");
        item.setWindowDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
