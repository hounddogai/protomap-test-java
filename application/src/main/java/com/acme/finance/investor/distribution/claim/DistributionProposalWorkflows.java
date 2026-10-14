package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DistributionProposalWorkflows {
    private DistributionProposalWorkflows() {}

    public static DistributionProposalService newDistributionProposalService(DistributionProposalStore store, Clock clock, Registry flags) {
        return new DistributionProposalService(
                store,
                DistributionProposalRules.defaultDistributionProposalValidator(),
                clock,
                new ArrayList<>(),
                DistributionProposalEngines.defaultDistributionProposalEngine(flags));
    }
}
