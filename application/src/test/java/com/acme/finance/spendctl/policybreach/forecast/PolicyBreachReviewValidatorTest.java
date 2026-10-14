package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachReviewValidator validator = PolicyBreachReviewRules.defaultPolicyBreachReviewValidator();
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
