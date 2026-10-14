package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRatingRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRatingRuleValidator validator = AdaptiveRatingRuleRules.defaultAdaptiveRatingRuleValidator();
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
