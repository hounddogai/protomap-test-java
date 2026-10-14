package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NexusVarianceWorkflows {
    private NexusVarianceWorkflows() {}

    public static NexusVarianceWorkflow newNexusVarianceWorkflow(NexusVarianceStore store, Clock clock, Registry flags) {
        return new NexusVarianceWorkflow(
                store,
                NexusVarianceRules.defaultNexusVarianceValidator(),
                clock,
                new ArrayList<>(),
                NexusVarianceEngines.defaultNexusVarianceEngine(flags));
    }
}
