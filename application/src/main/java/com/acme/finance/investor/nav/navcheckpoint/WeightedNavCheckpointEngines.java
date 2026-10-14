package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedNavCheckpointEngines {
    private WeightedNavCheckpointEngines() {}

    public static WeightedNavCheckpointEngine defaultWeightedNavCheckpointEngine() {
        return new WeightedNavCheckpointEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedNavCheckpointAdjuster(
                                new ArrayList<>(List.of(441.0, 1274.0, 5800.0, 8720.0)),
                                new ArrayList<>(List.of(1.1, 0.96, 0.82, 0.93))),
                        new LocaleWeightedNavCheckpointAdjuster(new HashMap<>(Map.of("online", 0.72, "retail", 1.23))),
                        new RoundingWeightedNavCheckpointAdjuster(1.0))),
                new ArrayList<>(),
                2.9,
                25169.3);
    }
}
