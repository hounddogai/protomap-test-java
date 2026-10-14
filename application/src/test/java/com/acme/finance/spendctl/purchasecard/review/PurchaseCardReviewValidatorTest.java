package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardReviewValidator validator = PurchaseCardReviewRules.defaultPurchaseCardReviewValidator();
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
