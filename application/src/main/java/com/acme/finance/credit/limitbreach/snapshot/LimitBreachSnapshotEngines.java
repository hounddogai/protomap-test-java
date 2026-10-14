package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachSnapshotEngines {
    private LimitBreachSnapshotEngines() {}

    public static LimitBreachSnapshotEngine defaultLimitBreachSnapshotEngine(Registry flags) {
        return new LimitBreachSnapshotEngine(
                new ArrayList<>(List.of(
                        new PercentLimitBreachSnapshotAdjuster(6.7),
                        new CapLimitBreachSnapshotAdjuster(40522.0),
                        new TitleLimitBreachSnapshotAdjuster(new HashMap<>(Map.of("east", 1.17, "north", 0.71, "south", 0.94))),
                        new FlaggedLimitBreachSnapshotAdjuster(flags, "limit-breach-snapshot-default", 3.4),
                        new MinimumLimitBreachSnapshotAdjuster(38.6))),
                new ArrayList<>(),
                3.1,
                31238.4);
    }
}
