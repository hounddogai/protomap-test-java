package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingAllocationProposalWorkflows {
    private PendingAllocationProposalWorkflows() {}

    public static PendingAllocationProposalManager newPendingAllocationProposalManager(PendingAllocationProposalStore store, Clock clock) {
        return new PendingAllocationProposalManager(
                store,
                PendingAllocationProposalRules.defaultPendingAllocationProposalValidator(),
                clock,
                new ArrayList<>(),
                PendingAllocationProposalEngines.defaultPendingAllocationProposalEngine());
    }
}
