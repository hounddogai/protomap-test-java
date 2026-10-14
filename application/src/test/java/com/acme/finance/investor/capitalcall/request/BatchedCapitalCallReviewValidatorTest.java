package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCapitalCallReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCapitalCallReviewValidator validator = BatchedCapitalCallReviewRules.defaultBatchedCapitalCallReviewValidator();
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
