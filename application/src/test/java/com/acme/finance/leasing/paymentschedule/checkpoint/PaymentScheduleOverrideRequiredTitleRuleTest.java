package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PaymentScheduleOverrideRequiredTitleRule rule = new PaymentScheduleOverrideRequiredTitleRule("payment schedule override needs this field");
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
