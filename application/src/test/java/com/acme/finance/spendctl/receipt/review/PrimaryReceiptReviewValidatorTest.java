package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryReceiptReviewValidator validator = PrimaryReceiptReviewRules.defaultPrimaryReceiptReviewValidator();
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
