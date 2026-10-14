package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualLeaseRollupWorkflows {
    private ManualLeaseRollupWorkflows() {}

    public static ManualLeaseRollupWorkflow newManualLeaseRollupWorkflow(ManualLeaseRollupStore store, Clock clock) {
        return new ManualLeaseRollupWorkflow(
                store,
                ManualLeaseRollupRules.defaultManualLeaseRollupValidator(),
                clock,
                new ArrayList<>(),
                ManualLeaseRollupEngines.defaultManualLeaseRollupEngine());
    }
}
