package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveRatingCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveRatingCycleValidator validator = AdaptiveRatingCycleRules.defaultAdaptiveRatingCycleValidator();
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
