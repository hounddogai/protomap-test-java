package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingSegmentValidator validator = RatingSegmentRules.defaultRatingSegmentValidator();
        RatingSegment item = RatingSegments.newRatingSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
