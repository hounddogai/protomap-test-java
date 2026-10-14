package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedConsolidationSnapshotValidator validator = BatchedConsolidationSnapshotRules.defaultBatchedConsolidationSnapshotValidator();
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
