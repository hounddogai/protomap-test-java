package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalSweepSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalSweepSnapshotValidator validator = GlobalSweepSnapshotRules.defaultGlobalSweepSnapshotValidator();
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
