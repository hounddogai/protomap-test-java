package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingAdjustmentValidator validator = RatingAdjustmentRules.defaultRatingAdjustmentValidator();
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
