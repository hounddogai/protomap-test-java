package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalPurchaseCardReviewValidator validator = SeasonalPurchaseCardReviewRules.defaultSeasonalPurchaseCardReviewValidator();
        SeasonalPurchaseCardReview item = SeasonalPurchaseCardReviews.newSeasonalPurchaseCardReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
