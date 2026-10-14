package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralAssignmentWorkflows {
    private DeferralAssignmentWorkflows() {}

    public static DeferralAssignmentService newDeferralAssignmentService(DeferralAssignmentStore store, Clock clock) {
        return new DeferralAssignmentService(
                store,
                DeferralAssignmentRules.defaultDeferralAssignmentValidator(),
                clock,
                new ArrayList<>());
    }
}
