package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PaymentScheduleGroupLabelLengthRule rule = new PaymentScheduleGroupLabelLengthRule(120);
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
