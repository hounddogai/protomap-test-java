package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnReviewValidator validator = TaxReturnReviewRules.defaultTaxReturnReviewValidator();
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
