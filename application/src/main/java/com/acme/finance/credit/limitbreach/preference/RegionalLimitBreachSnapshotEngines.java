package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalLimitBreachSnapshotEngines {
    private RegionalLimitBreachSnapshotEngines() {}

    public static RegionalLimitBreachSnapshotEngine defaultRegionalLimitBreachSnapshotEngine() {
        return new RegionalLimitBreachSnapshotEngine(
                new ArrayList<>(List.of(
                        new SourceRegionalLimitBreachSnapshotAdjuster(new HashMap<>(Map.of("west", 0.73))),
                        new RoundingRegionalLimitBreachSnapshotAdjuster(0.25),
                        new MinimumRegionalLimitBreachSnapshotAdjuster(47.8))),
                new ArrayList<>(),
                3.0,
                83384.3);
    }
}
