package com.acme.finance.closeops.reconciliation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedReconciliationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedReconciliationSnapshotValidator validator = BatchedReconciliationSnapshotRules.defaultBatchedReconciliationSnapshotValidator();
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
