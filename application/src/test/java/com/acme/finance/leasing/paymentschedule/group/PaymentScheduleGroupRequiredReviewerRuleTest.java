package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleGroupRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PaymentScheduleGroupRequiredReviewerRule rule = new PaymentScheduleGroupRequiredReviewerRule("payment schedule group needs a value");
        PaymentScheduleGroup item = PaymentScheduleGroups.newPaymentScheduleGroup("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
