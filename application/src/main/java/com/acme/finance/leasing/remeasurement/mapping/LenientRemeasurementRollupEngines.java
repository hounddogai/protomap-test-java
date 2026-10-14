package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientRemeasurementRollupEngines {
    private LenientRemeasurementRollupEngines() {}

    public static LenientRemeasurementRollupEngine defaultLenientRemeasurementRollupEngine() {
        return new LenientRemeasurementRollupEngine(
                new ArrayList<>(List.of(
                        new CapLenientRemeasurementRollupAdjuster(47163.0),
                        new PercentLenientRemeasurementRollupAdjuster(-0.3),
                        new LenientRemeasurementRollupRatioOffsetAdjuster(1.23),
                        new RoundingLenientRemeasurementRollupAdjuster(0.25),
                        new TieredLenientRemeasurementRollupAdjuster(
                                new ArrayList<>(List.of(3854.0, 4860.0, 8889.0)),
                                new ArrayList<>(List.of(0.9, 0.82, 0.85))),
                        new LabelLenientRemeasurementRollupAdjuster(
                                new HashMap<>(Map.of("north", 1.15, "west", 1.09, "central", 1.16))))),
                new ArrayList<>(),
                2.7,
                63632.1);
    }
}
