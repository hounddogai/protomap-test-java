package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseRollupWorkflows {
    private LeaseRollupWorkflows() {}

    public static LeaseRollupService newLeaseRollupService(LeaseRollupStore store, Clock clock) {
        return new LeaseRollupService(store, LeaseRollupRules.defaultLeaseRollupValidator(), clock, new ArrayList<>());
    }
}
