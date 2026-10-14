package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleBaselineEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PaymentScheduleBaselineEndsAtRangeRule rule = new PaymentScheduleBaselineEndsAtRangeRule(255, 3600);
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
