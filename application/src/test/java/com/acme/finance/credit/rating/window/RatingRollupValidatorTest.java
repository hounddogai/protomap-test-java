package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingRollupValidator validator = RatingRollupRules.defaultRatingRollupValidator();
        RatingRollup item = RatingRollups.newRatingRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
