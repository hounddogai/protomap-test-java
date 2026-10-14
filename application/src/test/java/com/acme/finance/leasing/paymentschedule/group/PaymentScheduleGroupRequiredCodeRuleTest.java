package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PaymentScheduleGroupRequiredCodeRule rule = new PaymentScheduleGroupRequiredCodeRule("payment schedule group needs this field");
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
