package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledDeferralAssignmentWorkflows {
    private ScheduledDeferralAssignmentWorkflows() {}

    public static ScheduledDeferralAssignmentService newScheduledDeferralAssignmentService(ScheduledDeferralAssignmentStore store, Clock clock, Registry flags) {
        return new ScheduledDeferralAssignmentService(
                store,
                ScheduledDeferralAssignmentRules.defaultScheduledDeferralAssignmentValidator(),
                clock,
                new ArrayList<>(),
                ScheduledDeferralAssignmentEngines.defaultScheduledDeferralAssignmentEngine(flags));
    }
}
