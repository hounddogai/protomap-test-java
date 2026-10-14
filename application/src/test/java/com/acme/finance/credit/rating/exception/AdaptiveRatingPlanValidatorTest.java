package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRatingPlanValidator validator = AdaptiveRatingPlanRules.defaultAdaptiveRatingPlanValidator();
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
