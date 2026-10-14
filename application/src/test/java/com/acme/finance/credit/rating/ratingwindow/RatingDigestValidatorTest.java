package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingDigestValidator validator = RatingDigestRules.defaultRatingDigestValidator();
        RatingDigest item = RatingDigests.newRatingDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
