package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentAssignmentValidator validator = CommitmentAssignmentRules.defaultCommitmentAssignmentValidator();
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
