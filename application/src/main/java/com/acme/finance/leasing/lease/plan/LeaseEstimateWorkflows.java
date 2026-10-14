package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseEstimateWorkflows {
    private LeaseEstimateWorkflows() {}

    public static LeaseEstimateDesk newLeaseEstimateDesk(LeaseEstimateStore store, Clock clock) {
        return new LeaseEstimateDesk(
                store,
                LeaseEstimateRules.defaultLeaseEstimateValidator(),
                clock,
                new ArrayList<>(),
                LeaseEstimateEngines.defaultLeaseEstimateEngine());
    }
}
