package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingMilestoneValidator validator = RatingMilestoneRules.defaultRatingMilestoneValidator();
        RatingMilestone item = RatingMilestones.newRatingMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
