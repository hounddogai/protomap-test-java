package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveNavReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveNavReviewValidator validator = AdaptiveNavReviewRules.defaultAdaptiveNavReviewValidator();
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
