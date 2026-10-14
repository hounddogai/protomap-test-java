package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleEntryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PaymentScheduleEntryNameLengthRule rule = new PaymentScheduleEntryNameLengthRule(255);
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
