package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingAllocationForecastWorkflows {
    private PendingAllocationForecastWorkflows() {}

    public static PendingAllocationForecastWorkflow newPendingAllocationForecastWorkflow(PendingAllocationForecastStore store, Clock clock) {
        return new PendingAllocationForecastWorkflow(
                store,
                PendingAllocationForecastRules.defaultPendingAllocationForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
