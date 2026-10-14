package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleSlotChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PaymentScheduleSlotChannelLengthRule rule = new PaymentScheduleSlotChannelLengthRule(64);
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
