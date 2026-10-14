package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationSnapshotWorkflows {
    private AllocationSnapshotWorkflows() {}

    public static AllocationSnapshotCoordinator newAllocationSnapshotCoordinator(AllocationSnapshotStore store, Clock clock, Registry flags) {
        return new AllocationSnapshotCoordinator(
                store,
                AllocationSnapshotRules.defaultAllocationSnapshotValidator(),
                clock,
                new ArrayList<>(),
                AllocationSnapshotEngines.defaultAllocationSnapshotEngine(flags));
    }
}
