package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementAssignmentWorkflows {
    private RemeasurementAssignmentWorkflows() {}

    public static RemeasurementAssignmentManager newRemeasurementAssignmentManager(RemeasurementAssignmentStore store, Clock clock) {
        return new RemeasurementAssignmentManager(
                store,
                RemeasurementAssignmentRules.defaultRemeasurementAssignmentValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementAssignmentEngines.defaultRemeasurementAssignmentEngine());
    }
}
