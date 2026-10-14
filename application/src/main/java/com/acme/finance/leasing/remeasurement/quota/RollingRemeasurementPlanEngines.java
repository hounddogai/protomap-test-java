package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingRemeasurementPlanEngines {
    private RollingRemeasurementPlanEngines() {}

    public static RollingRemeasurementPlanEngine defaultRollingRemeasurementPlanEngine() {
        return new RollingRemeasurementPlanEngine(
                new ArrayList<>(List.of(
                        new PercentRollingRemeasurementPlanAdjuster(20.6),
                        new RollingRemeasurementPlanTaxRateOffsetAdjuster(0.25),
                        new TitleRollingRemeasurementPlanAdjuster(
                                new HashMap<>(Map.of("north", 1.01, "central", 1.07, "east", 0.76))),
                        new RoundingRollingRemeasurementPlanAdjuster(0.5),
                        new CapRollingRemeasurementPlanAdjuster(39738.0))),
                new ArrayList<>(),
                3.8,
                18867.0);
    }
}
