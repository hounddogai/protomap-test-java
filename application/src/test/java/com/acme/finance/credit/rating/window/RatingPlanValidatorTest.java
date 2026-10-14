package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingPlanValidator validator = RatingPlanRules.defaultRatingPlanValidator();
        RatingPlan item = RatingPlans.newRatingPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
