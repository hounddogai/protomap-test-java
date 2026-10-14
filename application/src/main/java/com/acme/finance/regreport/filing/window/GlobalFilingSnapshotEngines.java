package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingSnapshotEngines {
    private GlobalFilingSnapshotEngines() {}

    public static GlobalFilingSnapshotEngine defaultGlobalFilingSnapshotEngine(Registry flags) {
        return new GlobalFilingSnapshotEngine(
                new ArrayList<>(List.of(
                        new GlobalFilingSnapshotCreatedAtOffsetAdjuster(0.45),
                        new CapGlobalFilingSnapshotAdjuster(25909.0),
                        new FlaggedGlobalFilingSnapshotAdjuster(flags, "global-filing-snapshot-primary", -1.9),
                        new TieredGlobalFilingSnapshotAdjuster(
                                new ArrayList<>(List.of(2714.0, 4755.0)),
                                new ArrayList<>(List.of(0.99, 0.81))),
                        new PercentGlobalFilingSnapshotAdjuster(-23.3),
                        new RoundingGlobalFilingSnapshotAdjuster(1.0))),
                new ArrayList<>(),
                1.8,
                63690.7);
    }
}
