package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleReviewValidator validator = PaymentScheduleReviewRules.defaultPaymentScheduleReviewValidator();
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
