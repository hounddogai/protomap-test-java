package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseBaselineWorkflows {
    private LeaseBaselineWorkflows() {}

    public static LeaseBaselineDesk newLeaseBaselineDesk(LeaseBaselineStore store, Clock clock) {
        return new LeaseBaselineDesk(
                store,
                LeaseBaselineRules.defaultLeaseBaselineValidator(),
                clock,
                new ArrayList<>(),
                LeaseBaselineEngines.defaultLeaseBaselineEngine());
    }
}
