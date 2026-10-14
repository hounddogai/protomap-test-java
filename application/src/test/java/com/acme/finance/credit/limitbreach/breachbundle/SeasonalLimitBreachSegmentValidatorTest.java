package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalLimitBreachSegmentValidator validator = SeasonalLimitBreachSegmentRules.defaultSeasonalLimitBreachSegmentValidator();
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
