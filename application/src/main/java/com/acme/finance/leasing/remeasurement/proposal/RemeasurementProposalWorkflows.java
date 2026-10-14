package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementProposalWorkflows {
    private RemeasurementProposalWorkflows() {}

    public static RemeasurementProposalWorkflow newRemeasurementProposalWorkflow(RemeasurementProposalStore store, Clock clock) {
        return new RemeasurementProposalWorkflow(
                store,
                RemeasurementProposalRules.defaultRemeasurementProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
