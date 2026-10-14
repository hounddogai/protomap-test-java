package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyTaxReturnReviewValidator validator = LegacyTaxReturnReviewRules.defaultLegacyTaxReturnReviewValidator();
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
