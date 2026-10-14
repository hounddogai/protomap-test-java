package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingRemeasurementProposalWorkflows {
    private PendingRemeasurementProposalWorkflows() {}

    public static PendingRemeasurementProposalManager newPendingRemeasurementProposalManager(PendingRemeasurementProposalStore store, Clock clock) {
        return new PendingRemeasurementProposalManager(
                store,
                PendingRemeasurementProposalRules.defaultPendingRemeasurementProposalValidator(),
                clock,
                new ArrayList<>(),
                PendingRemeasurementProposalEngines.defaultPendingRemeasurementProposalEngine());
    }
}
