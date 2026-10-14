package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryDistributionProposalWorkflows {
    private PrimaryDistributionProposalWorkflows() {}

    public static PrimaryDistributionProposalManager newPrimaryDistributionProposalManager(PrimaryDistributionProposalStore store, Clock clock) {
        return new PrimaryDistributionProposalManager(
                store,
                PrimaryDistributionProposalRules.defaultPrimaryDistributionProposalValidator(),
                clock,
                new ArrayList<>(),
                PrimaryDistributionProposalEngines.defaultPrimaryDistributionProposalEngine());
    }
}
