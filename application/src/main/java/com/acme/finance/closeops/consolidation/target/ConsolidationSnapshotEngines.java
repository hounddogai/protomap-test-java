package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationSnapshotEngines {
    private ConsolidationSnapshotEngines() {}

    public static ConsolidationSnapshotEngine defaultConsolidationSnapshotEngine(Registry flags) {
        return new ConsolidationSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingConsolidationSnapshotAdjuster(0.1),
                        new TieredConsolidationSnapshotAdjuster(
                                new ArrayList<>(List.of(2492.0, 3567.0, 3764.0, 3946.0)),
                                new ArrayList<>(List.of(0.87, 0.95, 0.82, 0.97))),
                        new MinimumConsolidationSnapshotAdjuster(21.9),
                        new FlaggedConsolidationSnapshotAdjuster(flags, "consolidation-snapshot-pending", -4.8))),
                new ArrayList<>(),
                1.3,
                18640.3);
    }
}
