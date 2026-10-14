package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleReviewChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PaymentScheduleReviewChannelLengthRule rule = new PaymentScheduleReviewChannelLengthRule(64);
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
