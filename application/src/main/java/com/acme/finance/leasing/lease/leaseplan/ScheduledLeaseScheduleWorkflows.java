package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledLeaseScheduleWorkflows {
    private ScheduledLeaseScheduleWorkflows() {}

    public static ScheduledLeaseScheduleWorkflow newScheduledLeaseScheduleWorkflow(ScheduledLeaseScheduleStore store, Clock clock, Registry flags) {
        return new ScheduledLeaseScheduleWorkflow(
                store,
                ScheduledLeaseScheduleRules.defaultScheduledLeaseScheduleValidator(),
                clock,
                new ArrayList<>(),
                ScheduledLeaseScheduleEngines.defaultScheduledLeaseScheduleEngine(flags));
    }
}
