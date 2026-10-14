package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantSnapshotEngines {
    private CovenantSnapshotEngines() {}

    public static CovenantSnapshotEngine defaultCovenantSnapshotEngine(Registry flags) {
        return new CovenantSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedCovenantSnapshotAdjuster(flags, "covenant-snapshot-tiered", -3.8),
                        new LabelCovenantSnapshotAdjuster(new HashMap<>(Map.of("west", 0.92, "east", 0.72))),
                        new MinimumCovenantSnapshotAdjuster(16.3))),
                new ArrayList<>(),
                1.3,
                77087.7);
    }
}
