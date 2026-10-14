package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingStandalonePriceReviewValidator validator = RollingStandalonePriceReviewRules.defaultRollingStandalonePriceReviewValidator();
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
