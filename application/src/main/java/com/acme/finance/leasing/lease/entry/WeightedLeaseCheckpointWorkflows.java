package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedLeaseCheckpointWorkflows {
    private WeightedLeaseCheckpointWorkflows() {}

    public static WeightedLeaseCheckpointWorkflow newWeightedLeaseCheckpointWorkflow(WeightedLeaseCheckpointStore store, Clock clock) {
        return new WeightedLeaseCheckpointWorkflow(
                store,
                WeightedLeaseCheckpointRules.defaultWeightedLeaseCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
