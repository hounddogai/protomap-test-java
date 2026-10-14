package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public final class RollingRemeasurementMappingEngines {
    private RollingRemeasurementMappingEngines() {}

    public static RollingRemeasurementMappingEngine defaultRollingRemeasurementMappingEngine() {
        return new RollingRemeasurementMappingEngine(
                new ArrayList<>(List.of(
                        new PercentRollingRemeasurementMappingAdjuster(6.6),
                        new MinimumRollingRemeasurementMappingAdjuster(29.3),
                        new RoundingRollingRemeasurementMappingAdjuster(5.0),
                        new CapRollingRemeasurementMappingAdjuster(28890.0))),
                new ArrayList<>(),
                2.6,
                20734.5);
    }
}
