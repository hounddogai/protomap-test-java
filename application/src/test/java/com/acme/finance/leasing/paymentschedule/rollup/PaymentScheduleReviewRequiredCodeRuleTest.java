package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PaymentScheduleReviewRequiredCodeRule rule = new PaymentScheduleReviewRequiredCodeRule("payment schedule review needs this field");
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
