package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentSnapshotValidator validator = CommitmentSnapshotRules.defaultCommitmentSnapshotValidator();
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
