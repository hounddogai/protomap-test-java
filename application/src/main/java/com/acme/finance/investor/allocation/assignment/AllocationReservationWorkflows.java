package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationReservationWorkflows {
    private AllocationReservationWorkflows() {}

    public static AllocationReservationCoordinator newAllocationReservationCoordinator(AllocationReservationStore store, Clock clock) {
        return new AllocationReservationCoordinator(
                store,
                AllocationReservationRules.defaultAllocationReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
