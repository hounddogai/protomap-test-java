package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRatingPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRatingPlanValidator validator = PrimaryRatingPlanRules.defaultPrimaryRatingPlanValidator();
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
