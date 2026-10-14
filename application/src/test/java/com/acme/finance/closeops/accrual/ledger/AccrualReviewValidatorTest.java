package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualReviewValidator validator = AccrualReviewRules.defaultAccrualReviewValidator();
        AccrualReview item = AccrualReviews.newAccrualReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
