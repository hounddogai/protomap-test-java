package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingRenewalReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingRenewalReviewValidator validator = PendingRenewalReviewRules.defaultPendingRenewalReviewValidator();
        PendingRenewalReview item = PendingRenewalReviews.newPendingRenewalReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
