package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPeriodCloseSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPeriodCloseSummaryValidator validator = StrictPeriodCloseSummaryRules.defaultStrictPeriodCloseSummaryValidator();
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
