package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationProposalWorkflows {
    private AllocationProposalWorkflows() {}

    public static AllocationProposalService newAllocationProposalService(AllocationProposalStore store, Clock clock, Registry flags) {
        return new AllocationProposalService(
                store,
                AllocationProposalRules.defaultAllocationProposalValidator(),
                clock,
                new ArrayList<>(),
                AllocationProposalEngines.defaultAllocationProposalEngine(flags));
    }
}
