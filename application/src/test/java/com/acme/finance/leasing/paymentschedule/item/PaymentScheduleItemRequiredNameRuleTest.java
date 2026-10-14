package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleItemRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PaymentScheduleItemRequiredNameRule rule = new PaymentScheduleItemRequiredNameRule("payment schedule item needs a value");
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
