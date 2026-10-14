package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementDraftWorkflows {
    private RemeasurementDraftWorkflows() {}

    public static RemeasurementDraftWorkflow newRemeasurementDraftWorkflow(RemeasurementDraftStore store, Clock clock, Registry flags) {
        return new RemeasurementDraftWorkflow(
                store,
                RemeasurementDraftRules.defaultRemeasurementDraftValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementDraftEngines.defaultRemeasurementDraftEngine(flags));
    }
}
