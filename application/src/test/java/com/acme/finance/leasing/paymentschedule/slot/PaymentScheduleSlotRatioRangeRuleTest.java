package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSlotRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PaymentScheduleSlotRatioRangeRule rule = new PaymentScheduleSlotRatioRangeRule(1.0, 2709.0);
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("x", "y");
        item.setRatio(2710.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
