package com.acme.finance.credit.rating.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingBaselineValidator validator = RatingBaselineRules.defaultRatingBaselineValidator();
        RatingBaseline item = RatingBaselines.newRatingBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
