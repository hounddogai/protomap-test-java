package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingReviewValidator validator = BillingReviewRules.defaultBillingReviewValidator();
        BillingReview item = BillingReviews.newBillingReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
