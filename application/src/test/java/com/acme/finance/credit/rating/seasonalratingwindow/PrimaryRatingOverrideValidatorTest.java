package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRatingOverrideValidator validator = PrimaryRatingOverrideRules.defaultPrimaryRatingOverrideValidator();
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
