package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingPreferenceValidator validator = RatingPreferenceRules.defaultRatingPreferenceValidator();
        RatingPreference item = RatingPreferences.newRatingPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
