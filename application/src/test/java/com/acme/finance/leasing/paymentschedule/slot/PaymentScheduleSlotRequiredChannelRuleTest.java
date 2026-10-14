package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleSlotRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        PaymentScheduleSlotRequiredChannelRule rule = new PaymentScheduleSlotRequiredChannelRule("payment schedule slot needs an entry");
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
