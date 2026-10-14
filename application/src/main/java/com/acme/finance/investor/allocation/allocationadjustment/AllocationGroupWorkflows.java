package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationGroupWorkflows {
    private AllocationGroupWorkflows() {}

    public static AllocationGroupDesk newAllocationGroupDesk(AllocationGroupStore store, Clock clock) {
        return new AllocationGroupDesk(
                store,
                AllocationGroupRules.defaultAllocationGroupValidator(),
                clock,
                new ArrayList<>(),
                AllocationGroupEngines.defaultAllocationGroupEngine());
    }
}
