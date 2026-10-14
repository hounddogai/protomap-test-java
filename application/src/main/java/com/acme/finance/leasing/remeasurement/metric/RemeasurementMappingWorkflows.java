package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementMappingWorkflows {
    private RemeasurementMappingWorkflows() {}

    public static RemeasurementMappingService newRemeasurementMappingService(RemeasurementMappingStore store, Clock clock) {
        return new RemeasurementMappingService(
                store,
                RemeasurementMappingRules.defaultRemeasurementMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
