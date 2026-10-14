package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationWindowWorkflows {
    private AllocationWindowWorkflows() {}

    public static AllocationWindowCoordinator newAllocationWindowCoordinator(AllocationWindowStore store, Clock clock) {
        return new AllocationWindowCoordinator(
                store,
                AllocationWindowRules.defaultAllocationWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
