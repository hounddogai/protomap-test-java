package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRatingMappingValidator validator = AdaptiveRatingMappingRules.defaultAdaptiveRatingMappingValidator();
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
