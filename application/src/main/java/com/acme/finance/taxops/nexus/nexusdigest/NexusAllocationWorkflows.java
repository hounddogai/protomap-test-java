package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusAllocationWorkflows {
    private NexusAllocationWorkflows() {}

    public static NexusAllocationDesk newNexusAllocationDesk(NexusAllocationStore store, Clock clock) {
        return new NexusAllocationDesk(
                store,
                NexusAllocationRules.defaultNexusAllocationValidator(),
                clock,
                new ArrayList<>(),
                NexusAllocationEngines.defaultNexusAllocationEngine());
    }
}
