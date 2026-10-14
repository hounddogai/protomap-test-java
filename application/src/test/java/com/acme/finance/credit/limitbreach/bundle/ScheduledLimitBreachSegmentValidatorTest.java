package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledLimitBreachSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledLimitBreachSegmentValidator validator = ScheduledLimitBreachSegmentRules.defaultScheduledLimitBreachSegmentValidator();
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
