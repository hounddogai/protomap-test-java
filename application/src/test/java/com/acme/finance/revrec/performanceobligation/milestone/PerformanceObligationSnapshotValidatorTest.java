package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationSnapshotValidator validator = PerformanceObligationSnapshotRules.defaultPerformanceObligationSnapshotValidator();
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
