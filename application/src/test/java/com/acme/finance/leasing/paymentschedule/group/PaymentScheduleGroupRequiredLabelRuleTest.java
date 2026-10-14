package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PaymentScheduleGroupRequiredLabelRule rule = new PaymentScheduleGroupRequiredLabelRule("payment schedule group needs a value");
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
