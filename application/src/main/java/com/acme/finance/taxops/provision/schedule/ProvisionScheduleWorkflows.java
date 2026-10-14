package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionScheduleWorkflows {
    private ProvisionScheduleWorkflows() {}

    public static ProvisionScheduleService newProvisionScheduleService(ProvisionScheduleStore store, Clock clock) {
        return new ProvisionScheduleService(
                store,
                ProvisionScheduleRules.defaultProvisionScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
