package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        PaymentScheduleOverrideBookingDateRangeRule rule = new PaymentScheduleOverrideBookingDateRangeRule(64, 120);
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("x", "y");
        item.setBookingDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
