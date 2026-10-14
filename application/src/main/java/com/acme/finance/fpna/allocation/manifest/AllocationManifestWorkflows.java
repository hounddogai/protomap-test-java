package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationManifestWorkflows {
    private AllocationManifestWorkflows() {}

    public static AllocationManifestWorkflow newAllocationManifestWorkflow(AllocationManifestStore store, Clock clock) {
        return new AllocationManifestWorkflow(
                store,
                AllocationManifestRules.defaultAllocationManifestValidator(),
                clock,
                new ArrayList<>(),
                AllocationManifestEngines.defaultAllocationManifestEngine());
    }
}
