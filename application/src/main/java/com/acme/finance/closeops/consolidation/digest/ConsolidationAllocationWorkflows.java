package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ConsolidationAllocationWorkflows {
    private ConsolidationAllocationWorkflows() {}

    public static ConsolidationAllocationManager newConsolidationAllocationManager(ConsolidationAllocationStore store, Clock clock, Registry flags) {
        return new ConsolidationAllocationManager(
                store,
                ConsolidationAllocationRules.defaultConsolidationAllocationValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationAllocationEngines.defaultConsolidationAllocationEngine(flags));
    }
}
