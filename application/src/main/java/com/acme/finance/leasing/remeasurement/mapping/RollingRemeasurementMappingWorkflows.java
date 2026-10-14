package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingRemeasurementMappingWorkflows {
    private RollingRemeasurementMappingWorkflows() {}

    public static RollingRemeasurementMappingDesk newRollingRemeasurementMappingDesk(RollingRemeasurementMappingStore store, Clock clock) {
        return new RollingRemeasurementMappingDesk(
                store,
                RollingRemeasurementMappingRules.defaultRollingRemeasurementMappingValidator(),
                clock,
                new ArrayList<>(),
                RollingRemeasurementMappingEngines.defaultRollingRemeasurementMappingEngine());
    }
}
