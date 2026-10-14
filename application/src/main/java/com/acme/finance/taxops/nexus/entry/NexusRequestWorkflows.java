package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NexusRequestWorkflows {
    private NexusRequestWorkflows() {}

    public static NexusRequestWorkflow newNexusRequestWorkflow(NexusRequestStore store, Clock clock, Registry flags) {
        return new NexusRequestWorkflow(
                store,
                NexusRequestRules.defaultNexusRequestValidator(),
                clock,
                new ArrayList<>(),
                NexusRequestEngines.defaultNexusRequestEngine(flags));
    }
}
