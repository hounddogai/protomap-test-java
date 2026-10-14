package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyEliminationRollupEngines {
    private LegacyEliminationRollupEngines() {}

    public static LegacyEliminationRollupEngine defaultLegacyEliminationRollupEngine() {
        return new LegacyEliminationRollupEngine(
                new ArrayList<>(List.of(
                        new TitleLegacyEliminationRollupAdjuster(new HashMap<>(Map.of("north", 1.24, "east", 0.72))),
                        new CapLegacyEliminationRollupAdjuster(7408.0),
                        new RoundingLegacyEliminationRollupAdjuster(1.0),
                        new PercentLegacyEliminationRollupAdjuster(7.8))),
                new ArrayList<>(),
                4.7,
                38261.4);
    }
}
