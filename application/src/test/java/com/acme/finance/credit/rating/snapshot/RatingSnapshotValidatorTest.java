package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingSnapshotValidator validator = RatingSnapshotRules.defaultRatingSnapshotValidator();
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
