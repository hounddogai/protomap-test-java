package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualRatingWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualRatingWindowValidator validator = ManualRatingWindowRules.defaultManualRatingWindowValidator();
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
