package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalVarianceCycleEngines {
    private SeasonalVarianceCycleEngines() {}

    public static SeasonalVarianceCycleEngine defaultSeasonalVarianceCycleEngine(Registry flags) {
        return new SeasonalVarianceCycleEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalVarianceCycleAdjuster(
                                new ArrayList<>(List.of(535.0, 3202.0, 5665.0, 6193.0)),
                                new ArrayList<>(List.of(0.99, 1.07, 0.94, 0.81))),
                        new PercentSeasonalVarianceCycleAdjuster(5.0),
                        new NameSeasonalVarianceCycleAdjuster(
                                new HashMap<>(Map.of("retail", 1.27, "central", 1.12, "online", 1.0))),
                        new RoundingSeasonalVarianceCycleAdjuster(0.5),
                        new FlaggedSeasonalVarianceCycleAdjuster(flags, "seasonal-variance-cycle-default", -9.1))),
                new ArrayList<>(),
                0.4,
                13639.9);
    }
}
