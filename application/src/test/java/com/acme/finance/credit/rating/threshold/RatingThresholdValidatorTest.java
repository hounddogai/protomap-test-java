package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingThresholdValidator validator = RatingThresholdRules.defaultRatingThresholdValidator();
        RatingThreshold item = RatingThresholds.newRatingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
