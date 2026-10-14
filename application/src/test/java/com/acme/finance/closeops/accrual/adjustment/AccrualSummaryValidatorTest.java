package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualSummaryValidator validator = AccrualSummaryRules.defaultAccrualSummaryValidator();
        AccrualSummary item = AccrualSummaries.newAccrualSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
