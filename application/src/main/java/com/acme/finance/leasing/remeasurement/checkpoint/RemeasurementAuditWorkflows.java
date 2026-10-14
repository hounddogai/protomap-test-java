package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementAuditWorkflows {
    private RemeasurementAuditWorkflows() {}

    public static RemeasurementAuditCoordinator newRemeasurementAuditCoordinator(RemeasurementAuditStore store, Clock clock) {
        return new RemeasurementAuditCoordinator(
                store,
                RemeasurementAuditRules.defaultRemeasurementAuditValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementAuditEngines.defaultRemeasurementAuditEngine());
    }
}
