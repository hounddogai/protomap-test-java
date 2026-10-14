package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PaymentScheduleBaselineRequiredCodeRule rule = new PaymentScheduleBaselineRequiredCodeRule("payment schedule baseline needs this field");
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
