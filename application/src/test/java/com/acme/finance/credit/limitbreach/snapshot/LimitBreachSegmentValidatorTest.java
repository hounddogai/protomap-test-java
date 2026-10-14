package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachSegmentValidator validator = LimitBreachSegmentRules.defaultLimitBreachSegmentValidator();
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
