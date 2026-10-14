package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusProposalWorkflows {
    private NexusProposalWorkflows() {}

    public static NexusProposalService newNexusProposalService(NexusProposalStore store, Clock clock) {
        return new NexusProposalService(
                store,
                NexusProposalRules.defaultNexusProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
