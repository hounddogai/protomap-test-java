package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PaymentScheduleSlotCodeLengthRule rule = new PaymentScheduleSlotCodeLengthRule(120);
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
