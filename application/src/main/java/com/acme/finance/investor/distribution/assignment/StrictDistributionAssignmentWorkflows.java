package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictDistributionAssignmentWorkflows {
    private StrictDistributionAssignmentWorkflows() {}

    public static StrictDistributionAssignmentService newStrictDistributionAssignmentService(StrictDistributionAssignmentStore store, Clock clock) {
        return new StrictDistributionAssignmentService(
                store,
                StrictDistributionAssignmentRules.defaultStrictDistributionAssignmentValidator(),
                clock,
                new ArrayList<>(),
                StrictDistributionAssignmentEngines.defaultStrictDistributionAssignmentEngine());
    }
}
