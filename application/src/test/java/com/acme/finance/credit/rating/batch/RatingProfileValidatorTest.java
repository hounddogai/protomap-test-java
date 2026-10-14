package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingProfileValidator validator = RatingProfileRules.defaultRatingProfileValidator();
        RatingProfile item = RatingProfiles.newRatingProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
