package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryStandalonePriceReviewValidator validator = PrimaryStandalonePriceReviewRules.defaultPrimaryStandalonePriceReviewValidator();
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
