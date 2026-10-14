package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveCommitmentProposalWorkflows {
    private AdaptiveCommitmentProposalWorkflows() {}

    public static AdaptiveCommitmentProposalWorkflow newAdaptiveCommitmentProposalWorkflow(AdaptiveCommitmentProposalStore store, Clock clock) {
        return new AdaptiveCommitmentProposalWorkflow(
                store,
                AdaptiveCommitmentProposalRules.defaultAdaptiveCommitmentProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
