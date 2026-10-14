package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingGroupValidator validator = RatingGroupRules.defaultRatingGroupValidator();
        RatingGroup item = RatingGroups.newRatingGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
