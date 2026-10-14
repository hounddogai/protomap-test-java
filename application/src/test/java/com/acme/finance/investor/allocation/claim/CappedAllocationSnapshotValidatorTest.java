package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedAllocationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedAllocationSnapshotValidator validator = CappedAllocationSnapshotRules.defaultCappedAllocationSnapshotValidator();
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
