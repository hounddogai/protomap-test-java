package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseScheduleWorkflows {
    private LeaseScheduleWorkflows() {}

    public static LeaseScheduleManager newLeaseScheduleManager(LeaseScheduleStore store, Clock clock, Registry flags) {
        return new LeaseScheduleManager(
                store,
                LeaseScheduleRules.defaultLeaseScheduleValidator(),
                clock,
                new ArrayList<>(),
                LeaseScheduleEngines.defaultLeaseScheduleEngine(flags));
    }
}
