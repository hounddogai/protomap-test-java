package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualRenewalScheduleWorkflows {
    private ManualRenewalScheduleWorkflows() {}

    public static ManualRenewalScheduleDesk newManualRenewalScheduleDesk(ManualRenewalScheduleStore store, Clock clock) {
        return new ManualRenewalScheduleDesk(
                store,
                ManualRenewalScheduleRules.defaultManualRenewalScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
