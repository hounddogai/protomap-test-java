package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyCreditLineSnapshotEngines {
    private LegacyCreditLineSnapshotEngines() {}

    public static LegacyCreditLineSnapshotEngine defaultLegacyCreditLineSnapshotEngine(Registry flags) {
        return new LegacyCreditLineSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyCreditLineSnapshotAdjuster(0.25),
                        new MinimumLegacyCreditLineSnapshotAdjuster(46.7),
                        new FlaggedLegacyCreditLineSnapshotAdjuster(flags, "legacy-credit-line-snapshot-weighted", -4.5))),
                new ArrayList<>(),
                2.9,
                14731.7);
    }
}
