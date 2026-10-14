package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationCheckpointWorkflows {
    private AllocationCheckpointWorkflows() {}

    public static AllocationCheckpointManager newAllocationCheckpointManager(AllocationCheckpointStore store, Clock clock, Registry flags) {
        return new AllocationCheckpointManager(
                store,
                AllocationCheckpointRules.defaultAllocationCheckpointValidator(),
                clock,
                new ArrayList<>(),
                AllocationCheckpointEngines.defaultAllocationCheckpointEngine(flags));
    }
}
