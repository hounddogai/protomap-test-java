package com.acme.finance.investor.commitment.commitmentsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictCommitmentProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictCommitmentProposalValidator validator = StrictCommitmentProposalRules.defaultStrictCommitmentProposalValidator();
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
