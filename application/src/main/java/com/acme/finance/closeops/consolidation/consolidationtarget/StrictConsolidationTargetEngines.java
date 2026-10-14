package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictConsolidationTargetEngines {
    private StrictConsolidationTargetEngines() {}

    public static StrictConsolidationTargetEngine defaultStrictConsolidationTargetEngine() {
        return new StrictConsolidationTargetEngine(
                new ArrayList<>(List.of(
                        new NameStrictConsolidationTargetAdjuster(new HashMap<>(Map.of("west", 1.12, "north", 1.23))),
                        new CapStrictConsolidationTargetAdjuster(12567.0),
                        new MinimumStrictConsolidationTargetAdjuster(23.1),
                        new TieredStrictConsolidationTargetAdjuster(
                                new ArrayList<>(List.of(2440.0, 2925.0, 5197.0, 8891.0)),
                                new ArrayList<>(List.of(0.9, 1.15, 1.17, 1.16))),
                        new PercentStrictConsolidationTargetAdjuster(17.7))),
                new ArrayList<>(),
                4.4,
                7374.0);
    }
}
