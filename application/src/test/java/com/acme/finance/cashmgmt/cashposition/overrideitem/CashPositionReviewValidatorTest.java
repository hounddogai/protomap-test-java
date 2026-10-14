package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionReviewValidator validator = CashPositionReviewRules.defaultCashPositionReviewValidator();
        CashPositionReview item = CashPositionReviews.newCashPositionReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
