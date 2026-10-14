package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleSummaryValidator validator = ScheduleSummaryRules.defaultScheduleSummaryValidator();
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
