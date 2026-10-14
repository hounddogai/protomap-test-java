package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleBaselineRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PaymentScheduleBaselineRequiredNameRule rule = new PaymentScheduleBaselineRequiredNameRule("payment schedule baseline needs an entry");
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
