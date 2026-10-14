package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictConsolidationProfileEngines {
    private StrictConsolidationProfileEngines() {}

    public static StrictConsolidationProfileEngine defaultStrictConsolidationProfileEngine() {
        return new StrictConsolidationProfileEngine(
                new ArrayList<>(List.of(
                        new CapStrictConsolidationProfileAdjuster(49322.0),
                        new RoundingStrictConsolidationProfileAdjuster(5.0),
                        new MinimumStrictConsolidationProfileAdjuster(10.7),
                        new RegionStrictConsolidationProfileAdjuster(new HashMap<>(Map.of("north", 1.26))),
                        new TieredStrictConsolidationProfileAdjuster(
                                new ArrayList<>(List.of(3766.0, 9426.0)),
                                new ArrayList<>(List.of(1.14, 1.02))))),
                new ArrayList<>(),
                2.6,
                95853.2);
    }
}
