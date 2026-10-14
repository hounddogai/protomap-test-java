package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleReviewSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        PaymentScheduleReviewSourceLengthRule rule = new PaymentScheduleReviewSourceLengthRule(64);
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("x", "y");
        item.setSource("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
