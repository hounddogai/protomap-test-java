package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseBatchWorkflows {
    private LeaseBatchWorkflows() {}

    public static LeaseBatchWorkflow newLeaseBatchWorkflow(LeaseBatchStore store, Clock clock) {
        return new LeaseBatchWorkflow(
                store,
                LeaseBatchRules.defaultLeaseBatchValidator(),
                clock,
                new ArrayList<>(),
                LeaseBatchEngines.defaultLeaseBatchEngine());
    }
}
