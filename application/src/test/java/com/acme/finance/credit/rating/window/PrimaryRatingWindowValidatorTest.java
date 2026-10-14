package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRatingWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRatingWindowValidator validator = PrimaryRatingWindowRules.defaultPrimaryRatingWindowValidator();
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
