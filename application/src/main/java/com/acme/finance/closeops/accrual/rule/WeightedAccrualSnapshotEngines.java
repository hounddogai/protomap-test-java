package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAccrualSnapshotEngines {
    private WeightedAccrualSnapshotEngines() {}

    public static WeightedAccrualSnapshotEngine defaultWeightedAccrualSnapshotEngine(Registry flags) {
        return new WeightedAccrualSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedAccrualSnapshotAdjuster(
                                new ArrayList<>(List.of(4907.0, 7710.0)),
                                new ArrayList<>(List.of(1.04, 0.85))),
                        new PercentWeightedAccrualSnapshotAdjuster(24.2),
                        new FlaggedWeightedAccrualSnapshotAdjuster(flags, "weighted-accrual-snapshot-scheduled", -3.1),
                        new ChannelWeightedAccrualSnapshotAdjuster(
                                new HashMap<>(Map.of("west", 1.26, "south", 0.85, "north", 1.18))))),
                new ArrayList<>(),
                4.8,
                2099.3);
    }
}
