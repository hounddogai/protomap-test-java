package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseCheckpointWorkflows {
    private LeaseCheckpointWorkflows() {}

    public static LeaseCheckpointManager newLeaseCheckpointManager(LeaseCheckpointStore store, Clock clock, Registry flags) {
        return new LeaseCheckpointManager(
                store,
                LeaseCheckpointRules.defaultLeaseCheckpointValidator(),
                clock,
                new ArrayList<>(),
                LeaseCheckpointEngines.defaultLeaseCheckpointEngine(flags));
    }
}
