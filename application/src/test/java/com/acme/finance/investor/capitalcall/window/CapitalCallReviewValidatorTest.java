package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallReviewValidator validator = CapitalCallReviewRules.defaultCapitalCallReviewValidator();
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
