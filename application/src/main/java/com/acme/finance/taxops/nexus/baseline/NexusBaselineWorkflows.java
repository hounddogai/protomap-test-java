package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusBaselineWorkflows {
    private NexusBaselineWorkflows() {}

    public static NexusBaselineDesk newNexusBaselineDesk(NexusBaselineStore store, Clock clock) {
        return new NexusBaselineDesk(
                store,
                NexusBaselineRules.defaultNexusBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
