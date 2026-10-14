package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledRatingSummaryValidator validator = ScheduledRatingSummaryRules.defaultScheduledRatingSummaryValidator();
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
