package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackRemeasurementRollupEngines {
    private FallbackRemeasurementRollupEngines() {}

    public static FallbackRemeasurementRollupEngine defaultFallbackRemeasurementRollupEngine(Registry flags) {
        return new FallbackRemeasurementRollupEngine(
                new ArrayList<>(List.of(
                        new CapFallbackRemeasurementRollupAdjuster(12977.0),
                        new FlaggedFallbackRemeasurementRollupAdjuster(flags, "fallback-remeasurement-rollup-seasonal", -8.2),
                        new RoundingFallbackRemeasurementRollupAdjuster(0.05),
                        new NameFallbackRemeasurementRollupAdjuster(new HashMap<>(Map.of("south", 0.99))),
                        new MinimumFallbackRemeasurementRollupAdjuster(16.8),
                        new FallbackRemeasurementRollupTaxRateOffsetAdjuster(0.23))),
                new ArrayList<>(),
                4.8,
                63471.9);
    }
}
