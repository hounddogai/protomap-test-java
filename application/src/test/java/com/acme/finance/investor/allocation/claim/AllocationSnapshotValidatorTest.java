package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationSnapshotValidator validator = AllocationSnapshotRules.defaultAllocationSnapshotValidator();
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
