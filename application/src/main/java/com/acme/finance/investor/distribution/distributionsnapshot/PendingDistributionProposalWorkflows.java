package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingDistributionProposalWorkflows {
    private PendingDistributionProposalWorkflows() {}

    public static PendingDistributionProposalWorkflow newPendingDistributionProposalWorkflow(PendingDistributionProposalStore store, Clock clock) {
        return new PendingDistributionProposalWorkflow(
                store,
                PendingDistributionProposalRules.defaultPendingDistributionProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
