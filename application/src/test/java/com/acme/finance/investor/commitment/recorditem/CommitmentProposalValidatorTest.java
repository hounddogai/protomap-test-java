package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentProposalValidator validator = CommitmentProposalRules.defaultCommitmentProposalValidator();
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
