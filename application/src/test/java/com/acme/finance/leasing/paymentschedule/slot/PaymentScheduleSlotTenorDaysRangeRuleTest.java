package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSlotTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PaymentScheduleSlotTenorDaysRangeRule rule = new PaymentScheduleSlotTenorDaysRangeRule(32, 64);
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("x", "y");
        item.setTenorDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
