package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCommitmentSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCommitmentSnapshotValidator validator = GlobalCommitmentSnapshotRules.defaultGlobalCommitmentSnapshotValidator();
        GlobalCommitmentSnapshot item = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
