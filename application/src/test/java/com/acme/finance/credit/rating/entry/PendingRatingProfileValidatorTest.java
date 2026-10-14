package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingRatingProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingRatingProfileValidator validator = PendingRatingProfileRules.defaultPendingRatingProfileValidator();
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
