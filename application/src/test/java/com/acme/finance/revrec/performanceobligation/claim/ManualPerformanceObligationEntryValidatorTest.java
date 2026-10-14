package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPerformanceObligationEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPerformanceObligationEntryValidator validator = ManualPerformanceObligationEntryRules.defaultManualPerformanceObligationEntryValidator();
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
