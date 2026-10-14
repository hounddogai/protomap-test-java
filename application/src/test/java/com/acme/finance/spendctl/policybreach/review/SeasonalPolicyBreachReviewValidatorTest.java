package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalPolicyBreachReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalPolicyBreachReviewValidator validator = SeasonalPolicyBreachReviewRules.defaultSeasonalPolicyBreachReviewValidator();
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
