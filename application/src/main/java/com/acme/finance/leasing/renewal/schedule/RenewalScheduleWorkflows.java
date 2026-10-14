package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalScheduleWorkflows {
    private RenewalScheduleWorkflows() {}

    public static RenewalScheduleWorkflow newRenewalScheduleWorkflow(RenewalScheduleStore store, Clock clock) {
        return new RenewalScheduleWorkflow(
                store,
                RenewalScheduleRules.defaultRenewalScheduleValidator(),
                clock,
                new ArrayList<>(),
                RenewalScheduleEngines.defaultRenewalScheduleEngine());
    }
}
