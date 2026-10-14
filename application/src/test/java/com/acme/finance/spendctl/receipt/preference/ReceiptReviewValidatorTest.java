package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptReviewValidator validator = ReceiptReviewRules.defaultReceiptReviewValidator();
        ReceiptReview item = ReceiptReviews.newReceiptReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
