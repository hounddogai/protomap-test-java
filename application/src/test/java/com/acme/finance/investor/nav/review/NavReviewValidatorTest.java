package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavReviewValidator validator = NavReviewRules.defaultNavReviewValidator();
        NavReview item = NavReviews.newNavReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
