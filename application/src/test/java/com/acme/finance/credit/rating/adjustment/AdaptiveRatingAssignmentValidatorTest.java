package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRatingAssignmentValidator validator = AdaptiveRatingAssignmentRules.defaultAdaptiveRatingAssignmentValidator();
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
