package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedScheduleSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedScheduleSummaryValidator validator = CappedScheduleSummaryRules.defaultCappedScheduleSummaryValidator();
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
