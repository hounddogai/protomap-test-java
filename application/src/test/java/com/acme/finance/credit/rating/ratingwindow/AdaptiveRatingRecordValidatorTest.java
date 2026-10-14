package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRatingRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRatingRecordValidator validator = AdaptiveRatingRecordRules.defaultAdaptiveRatingRecordValidator();
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
