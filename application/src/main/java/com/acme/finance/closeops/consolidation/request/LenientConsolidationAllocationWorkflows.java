package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientConsolidationAllocationWorkflows {
    private LenientConsolidationAllocationWorkflows() {}

    public static LenientConsolidationAllocationWorkflow newLenientConsolidationAllocationWorkflow(LenientConsolidationAllocationStore store, Clock clock, Registry flags) {
        return new LenientConsolidationAllocationWorkflow(
                store,
                LenientConsolidationAllocationRules.defaultLenientConsolidationAllocationValidator(),
                clock,
                new ArrayList<>(),
                LenientConsolidationAllocationEngines.defaultLenientConsolidationAllocationEngine(flags));
    }
}
