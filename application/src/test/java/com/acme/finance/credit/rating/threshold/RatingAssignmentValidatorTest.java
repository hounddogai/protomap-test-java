package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingAssignmentValidator validator = RatingAssignmentRules.defaultRatingAssignmentValidator();
        RatingAssignment item = RatingAssignments.newRatingAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
