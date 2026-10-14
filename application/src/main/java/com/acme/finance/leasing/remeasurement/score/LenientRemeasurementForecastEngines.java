package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientRemeasurementForecastEngines {
    private LenientRemeasurementForecastEngines() {}

    public static LenientRemeasurementForecastEngine defaultLenientRemeasurementForecastEngine() {
        return new LenientRemeasurementForecastEngine(
                new ArrayList<>(List.of(
                        new CapLenientRemeasurementForecastAdjuster(31450.0),
                        new LenientRemeasurementForecastGraceDaysOffsetAdjuster(0.64),
                        new SourceLenientRemeasurementForecastAdjuster(new HashMap<>(Map.of("south", 0.99, "central", 1.37))),
                        new PercentLenientRemeasurementForecastAdjuster(9.1),
                        new MinimumLenientRemeasurementForecastAdjuster(11.0))),
                new ArrayList<>(),
                0.6,
                1371.3);
    }
}
