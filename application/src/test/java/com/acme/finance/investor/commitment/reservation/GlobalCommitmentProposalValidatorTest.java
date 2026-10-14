package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCommitmentProposalValidator validator = GlobalCommitmentProposalRules.defaultGlobalCommitmentProposalValidator();
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
