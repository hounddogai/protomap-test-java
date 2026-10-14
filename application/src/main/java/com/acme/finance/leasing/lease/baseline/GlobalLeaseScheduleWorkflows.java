package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalLeaseScheduleWorkflows {
    private GlobalLeaseScheduleWorkflows() {}

    public static GlobalLeaseScheduleManager newGlobalLeaseScheduleManager(GlobalLeaseScheduleStore store, Clock clock) {
        return new GlobalLeaseScheduleManager(
                store,
                GlobalLeaseScheduleRules.defaultGlobalLeaseScheduleValidator(),
                clock,
                new ArrayList<>(),
                GlobalLeaseScheduleEngines.defaultGlobalLeaseScheduleEngine());
    }
}
