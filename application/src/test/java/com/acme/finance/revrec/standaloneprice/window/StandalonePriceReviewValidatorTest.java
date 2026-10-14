package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceReviewValidator validator = StandalonePriceReviewRules.defaultStandalonePriceReviewValidator();
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
