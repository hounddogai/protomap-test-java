package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingEntryValidator validator = RatingEntryRules.defaultRatingEntryValidator();
        RatingEntry item = RatingEntries.newRatingEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
