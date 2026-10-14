package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusSummaryWorkflows {
    private NexusSummaryWorkflows() {}

    public static NexusSummaryCoordinator newNexusSummaryCoordinator(NexusSummaryStore store, Clock clock) {
        return new NexusSummaryCoordinator(
                store,
                NexusSummaryRules.defaultNexusSummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
