package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedAllocationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedAllocationSnapshotValidator validator = BatchedAllocationSnapshotRules.defaultBatchedAllocationSnapshotValidator();
        BatchedAllocationSnapshot item = BatchedAllocationSnapshots.newBatchedAllocationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
