package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationScheduleWorkflows {
    private AllocationScheduleWorkflows() {}

    public static AllocationScheduleCoordinator newAllocationScheduleCoordinator(AllocationScheduleStore store, Clock clock, Registry flags) {
        return new AllocationScheduleCoordinator(
                store,
                AllocationScheduleRules.defaultAllocationScheduleValidator(),
                clock,
                new ArrayList<>(),
                AllocationScheduleEngines.defaultAllocationScheduleEngine(flags));
    }
}
