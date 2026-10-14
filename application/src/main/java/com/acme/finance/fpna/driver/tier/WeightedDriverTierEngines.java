package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedDriverTierEngines {
    private WeightedDriverTierEngines() {}

    public static WeightedDriverTierEngine defaultWeightedDriverTierEngine() {
        return new WeightedDriverTierEngine(
                new ArrayList<>(List.of(
                        new TitleWeightedDriverTierAdjuster(new HashMap<>(Map.of("online", 0.8, "north", 1.32))),
                        new MinimumWeightedDriverTierAdjuster(35.0),
                        new TieredWeightedDriverTierAdjuster(
                                new ArrayList<>(List.of(1975.0, 2431.0)),
                                new ArrayList<>(List.of(1.04, 1.18))))),
                new ArrayList<>(),
                0.5,
                13439.7);
    }
}
