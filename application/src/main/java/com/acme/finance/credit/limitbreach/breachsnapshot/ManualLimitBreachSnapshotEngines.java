package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualLimitBreachSnapshotEngines {
    private ManualLimitBreachSnapshotEngines() {}

    public static ManualLimitBreachSnapshotEngine defaultManualLimitBreachSnapshotEngine(Registry flags) {
        return new ManualLimitBreachSnapshotEngine(
                new ArrayList<>(List.of(
                        new TitleManualLimitBreachSnapshotAdjuster(
                                new HashMap<>(Map.of("south", 1.28, "central", 1.08, "north", 1.34))),
                        new ManualLimitBreachSnapshotApprovalLimitOffsetAdjuster(0.94),
                        new FlaggedManualLimitBreachSnapshotAdjuster(flags, "manual-limit-breach-snapshot-legacy", 1.3),
                        new TieredManualLimitBreachSnapshotAdjuster(
                                new ArrayList<>(List.of(1122.0, 2020.0, 9479.0)),
                                new ArrayList<>(List.of(0.95, 1.13, 1.11))))),
                new ArrayList<>(),
                0.8,
                85981.0);
    }
}
