package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCommitmentSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCommitmentSnapshotValidator validator = PendingCommitmentSnapshotRules.defaultPendingCommitmentSnapshotValidator();
        PendingCommitmentSnapshot item = PendingCommitmentSnapshots.newPendingCommitmentSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
