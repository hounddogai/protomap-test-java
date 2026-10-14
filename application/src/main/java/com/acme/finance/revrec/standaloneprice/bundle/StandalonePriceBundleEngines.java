package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceBundleEngines {
    private StandalonePriceBundleEngines() {}

    public static StandalonePriceBundleEngine defaultStandalonePriceBundleEngine() {
        return new StandalonePriceBundleEngine(
                new ArrayList<>(List.of(
                        new CapStandalonePriceBundleAdjuster(45386.0),
                        new RoundingStandalonePriceBundleAdjuster(1.0),
                        new RegionStandalonePriceBundleAdjuster(
                                new HashMap<>(Map.of("north", 1.38, "online", 0.7, "central", 1.18))),
                        new MinimumStandalonePriceBundleAdjuster(38.7),
                        new StandalonePriceBundleCapacityOffsetAdjuster(1.24),
                        new TieredStandalonePriceBundleAdjuster(
                                new ArrayList<>(List.of(2086.0, 7213.0)),
                                new ArrayList<>(List.of(1.09, 1.09))))),
                new ArrayList<>(),
                4.2,
                6467.1);
    }
}
