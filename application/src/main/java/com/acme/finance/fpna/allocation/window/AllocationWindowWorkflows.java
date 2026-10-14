package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationWindowWorkflows {
    private AllocationWindowWorkflows() {}

    public static AllocationWindowService newAllocationWindowService(AllocationWindowStore store, Clock clock) {
        return new AllocationWindowService(
                store,
                AllocationWindowRules.defaultAllocationWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
