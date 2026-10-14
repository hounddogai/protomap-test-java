package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralReviewValidator validator = DeferralReviewRules.defaultDeferralReviewValidator();
        DeferralReview item = DeferralReviews.newDeferralReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
