package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackConsolidationAllocationWorkflows {
    private FallbackConsolidationAllocationWorkflows() {}

    public static FallbackConsolidationAllocationWorkflow newFallbackConsolidationAllocationWorkflow(FallbackConsolidationAllocationStore store, Clock clock, Registry flags) {
        return new FallbackConsolidationAllocationWorkflow(
                store,
                FallbackConsolidationAllocationRules.defaultFallbackConsolidationAllocationValidator(),
                clock,
                new ArrayList<>(),
                FallbackConsolidationAllocationEngines.defaultFallbackConsolidationAllocationEngine(flags));
    }
}
