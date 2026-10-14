package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationGroupWorkflows {
    private AllocationGroupWorkflows() {}

    public static AllocationGroupDesk newAllocationGroupDesk(AllocationGroupStore store, Clock clock, Registry flags) {
        return new AllocationGroupDesk(
                store,
                AllocationGroupRules.defaultAllocationGroupValidator(),
                clock,
                new ArrayList<>(),
                AllocationGroupEngines.defaultAllocationGroupEngine(flags));
    }
}
