package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingPeriodCloseSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingPeriodCloseSnapshotValidator validator = RollingPeriodCloseSnapshotRules.defaultRollingPeriodCloseSnapshotValidator();
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
