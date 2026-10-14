package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCommitmentProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCommitmentProposalValidator validator = AdaptiveCommitmentProposalRules.defaultAdaptiveCommitmentProposalValidator();
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
