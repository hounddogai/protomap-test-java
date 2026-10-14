package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PaymentScheduleMilestoneRequiredCodeRule rule = new PaymentScheduleMilestoneRequiredCodeRule("payment schedule milestone needs this field");
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
