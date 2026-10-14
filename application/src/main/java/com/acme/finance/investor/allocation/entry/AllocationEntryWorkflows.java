package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationEntryWorkflows {
    private AllocationEntryWorkflows() {}

    public static AllocationEntryCoordinator newAllocationEntryCoordinator(AllocationEntryStore store, Clock clock, Registry flags) {
        return new AllocationEntryCoordinator(
                store,
                AllocationEntryRules.defaultAllocationEntryValidator(),
                clock,
                new ArrayList<>(),
                AllocationEntryEngines.defaultAllocationEntryEngine(flags));
    }
}
