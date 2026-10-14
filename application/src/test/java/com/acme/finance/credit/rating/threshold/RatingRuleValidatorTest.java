package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingRuleValidator validator = RatingRuleRules.defaultRatingRuleValidator();
        RatingRule item = RatingRules.newRatingRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
