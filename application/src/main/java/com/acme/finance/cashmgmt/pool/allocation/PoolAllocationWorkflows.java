package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PoolAllocationWorkflows {
    private PoolAllocationWorkflows() {}

    public static PoolAllocationWorkflow newPoolAllocationWorkflow(PoolAllocationStore store, Clock clock) {
        return new PoolAllocationWorkflow(
                store,
                PoolAllocationRules.defaultPoolAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
