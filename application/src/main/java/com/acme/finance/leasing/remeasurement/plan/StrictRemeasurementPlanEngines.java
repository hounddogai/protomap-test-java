package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public final class StrictRemeasurementPlanEngines {
    private StrictRemeasurementPlanEngines() {}

    public static StrictRemeasurementPlanEngine defaultStrictRemeasurementPlanEngine() {
        return new StrictRemeasurementPlanEngine(
                new ArrayList<>(List.of(
                        new TieredStrictRemeasurementPlanAdjuster(
                                new ArrayList<>(List.of(1051.0, 4166.0, 5597.0, 6856.0)),
                                new ArrayList<>(List.of(1.13, 0.92, 0.93, 0.95))),
                        new PercentStrictRemeasurementPlanAdjuster(-0.4),
                        new RoundingStrictRemeasurementPlanAdjuster(5.0),
                        new StrictRemeasurementPlanExpiresAtOffsetAdjuster(0.34))),
                new ArrayList<>(),
                4.8,
                80980.0);
    }
}
