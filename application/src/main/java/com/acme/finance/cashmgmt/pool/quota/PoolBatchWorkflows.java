package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PoolBatchWorkflows {
    private PoolBatchWorkflows() {}

    public static PoolBatchWorkflow newPoolBatchWorkflow(PoolBatchStore store, Clock clock, Registry flags) {
        return new PoolBatchWorkflow(
                store,
                PoolBatchRules.defaultPoolBatchValidator(),
                clock,
                new ArrayList<>(),
                PoolBatchEngines.defaultPoolBatchEngine(flags));
    }
}
