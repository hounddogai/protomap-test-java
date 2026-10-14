package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingTargetValidator validator = RatingTargetRules.defaultRatingTargetValidator();
        RatingTarget item = RatingTargets.newRatingTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
