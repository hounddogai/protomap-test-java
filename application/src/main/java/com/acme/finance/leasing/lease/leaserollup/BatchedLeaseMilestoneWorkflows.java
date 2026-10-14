package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedLeaseMilestoneWorkflows {
    private BatchedLeaseMilestoneWorkflows() {}

    public static BatchedLeaseMilestoneCoordinator newBatchedLeaseMilestoneCoordinator(BatchedLeaseMilestoneStore store, Clock clock, Registry flags) {
        return new BatchedLeaseMilestoneCoordinator(
                store,
                BatchedLeaseMilestoneRules.defaultBatchedLeaseMilestoneValidator(),
                clock,
                new ArrayList<>(),
                BatchedLeaseMilestoneEngines.defaultBatchedLeaseMilestoneEngine(flags));
    }
}
