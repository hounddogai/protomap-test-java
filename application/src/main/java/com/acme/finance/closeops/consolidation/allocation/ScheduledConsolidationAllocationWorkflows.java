package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledConsolidationAllocationWorkflows {
    private ScheduledConsolidationAllocationWorkflows() {}

    public static ScheduledConsolidationAllocationManager newScheduledConsolidationAllocationManager(ScheduledConsolidationAllocationStore store, Clock clock, Registry flags) {
        return new ScheduledConsolidationAllocationManager(
                store,
                ScheduledConsolidationAllocationRules.defaultScheduledConsolidationAllocationValidator(),
                clock,
                new ArrayList<>(),
                ScheduledConsolidationAllocationEngines.defaultScheduledConsolidationAllocationEngine(flags));
    }
}
