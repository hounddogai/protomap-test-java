package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleItemCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        PaymentScheduleItemCategoryLengthRule rule = new PaymentScheduleItemCategoryLengthRule(3600);
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
