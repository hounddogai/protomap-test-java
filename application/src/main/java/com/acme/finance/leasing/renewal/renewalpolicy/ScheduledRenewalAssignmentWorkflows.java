package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledRenewalAssignmentWorkflows {
    private ScheduledRenewalAssignmentWorkflows() {}

    public static ScheduledRenewalAssignmentDesk newScheduledRenewalAssignmentDesk(ScheduledRenewalAssignmentStore store, Clock clock, Registry flags) {
        return new ScheduledRenewalAssignmentDesk(
                store,
                ScheduledRenewalAssignmentRules.defaultScheduledRenewalAssignmentValidator(),
                clock,
                new ArrayList<>(),
                ScheduledRenewalAssignmentEngines.defaultScheduledRenewalAssignmentEngine(flags));
    }
}
