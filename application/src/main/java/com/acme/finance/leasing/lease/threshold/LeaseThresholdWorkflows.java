package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseThresholdWorkflows {
    private LeaseThresholdWorkflows() {}

    public static LeaseThresholdCoordinator newLeaseThresholdCoordinator(LeaseThresholdStore store, Clock clock, Registry flags) {
        return new LeaseThresholdCoordinator(
                store,
                LeaseThresholdRules.defaultLeaseThresholdValidator(),
                clock,
                new ArrayList<>(),
                LeaseThresholdEngines.defaultLeaseThresholdEngine(flags));
    }
}
