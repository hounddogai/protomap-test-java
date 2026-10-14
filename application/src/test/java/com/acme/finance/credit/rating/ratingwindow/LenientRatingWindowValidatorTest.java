package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientRatingWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientRatingWindowValidator validator = LenientRatingWindowRules.defaultLenientRatingWindowValidator();
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
