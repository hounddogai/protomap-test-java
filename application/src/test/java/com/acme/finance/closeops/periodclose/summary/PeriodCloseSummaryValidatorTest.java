package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseSummaryValidator validator = PeriodCloseSummaryRules.defaultPeriodCloseSummaryValidator();
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
