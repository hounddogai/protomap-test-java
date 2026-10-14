package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementTargetWorkflows {
    private RemeasurementTargetWorkflows() {}

    public static RemeasurementTargetWorkflow newRemeasurementTargetWorkflow(RemeasurementTargetStore store, Clock clock) {
        return new RemeasurementTargetWorkflow(
                store,
                RemeasurementTargetRules.defaultRemeasurementTargetValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementTargetEngines.defaultRemeasurementTargetEngine());
    }
}
