package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusTargetWorkflows {
    private NexusTargetWorkflows() {}

    public static NexusTargetService newNexusTargetService(NexusTargetStore store, Clock clock) {
        return new NexusTargetService(
                store,
                NexusTargetRules.defaultNexusTargetValidator(),
                clock,
                new ArrayList<>(),
                NexusTargetEngines.defaultNexusTargetEngine());
    }
}
