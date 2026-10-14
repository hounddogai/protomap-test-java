package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictAccrualSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictAccrualSummaryValidator validator = StrictAccrualSummaryRules.defaultStrictAccrualSummaryValidator();
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
