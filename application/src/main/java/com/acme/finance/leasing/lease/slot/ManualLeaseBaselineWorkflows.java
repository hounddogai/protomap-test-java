package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualLeaseBaselineWorkflows {
    private ManualLeaseBaselineWorkflows() {}

    public static ManualLeaseBaselineCoordinator newManualLeaseBaselineCoordinator(ManualLeaseBaselineStore store, Clock clock) {
        return new ManualLeaseBaselineCoordinator(
                store,
                ManualLeaseBaselineRules.defaultManualLeaseBaselineValidator(),
                clock,
                new ArrayList<>(),
                ManualLeaseBaselineEngines.defaultManualLeaseBaselineEngine());
    }
}
