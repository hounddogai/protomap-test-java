package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitSnapshotEngines {
    private SpendLimitSnapshotEngines() {}

    public static SpendLimitSnapshotEngine defaultSpendLimitSnapshotEngine(Registry flags) {
        return new SpendLimitSnapshotEngine(
                new ArrayList<>(List.of(
                        new PercentSpendLimitSnapshotAdjuster(16.3),
                        new SegmentSpendLimitSnapshotAdjuster(new HashMap<>(Map.of("west", 1.27, "south", 0.72))),
                        new CapSpendLimitSnapshotAdjuster(2898.0),
                        new MinimumSpendLimitSnapshotAdjuster(23.3),
                        new RoundingSpendLimitSnapshotAdjuster(0.05),
                        new FlaggedSpendLimitSnapshotAdjuster(flags, "spend-limit-snapshot-scheduled", 3.3))),
                new ArrayList<>(),
                1.9,
                51249.7);
    }
}
