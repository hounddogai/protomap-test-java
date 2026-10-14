package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictRenewalScheduleWorkflows {
    private StrictRenewalScheduleWorkflows() {}

    public static StrictRenewalScheduleService newStrictRenewalScheduleService(StrictRenewalScheduleStore store, Clock clock) {
        return new StrictRenewalScheduleService(
                store,
                StrictRenewalScheduleRules.defaultStrictRenewalScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
