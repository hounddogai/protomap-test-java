package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingLeaseProposalWorkflows {
    private PendingLeaseProposalWorkflows() {}

    public static PendingLeaseProposalCoordinator newPendingLeaseProposalCoordinator(PendingLeaseProposalStore store, Clock clock) {
        return new PendingLeaseProposalCoordinator(
                store,
                PendingLeaseProposalRules.defaultPendingLeaseProposalValidator(),
                clock,
                new ArrayList<>(),
                PendingLeaseProposalEngines.defaultPendingLeaseProposalEngine());
    }
}
