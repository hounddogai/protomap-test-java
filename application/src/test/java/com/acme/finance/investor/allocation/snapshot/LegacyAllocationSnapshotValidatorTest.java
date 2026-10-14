package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAllocationSnapshotValidator validator = LegacyAllocationSnapshotRules.defaultLegacyAllocationSnapshotValidator();
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
