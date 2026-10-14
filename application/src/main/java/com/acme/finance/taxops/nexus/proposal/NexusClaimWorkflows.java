package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusClaimWorkflows {
    private NexusClaimWorkflows() {}

    public static NexusClaimCoordinator newNexusClaimCoordinator(NexusClaimStore store, Clock clock) {
        return new NexusClaimCoordinator(store, NexusClaimRules.defaultNexusClaimValidator(), clock, new ArrayList<>());
    }
}
