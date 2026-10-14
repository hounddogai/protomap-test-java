package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VarianceSnapshotEngines {
    private VarianceSnapshotEngines() {}

    public static VarianceSnapshotEngine defaultVarianceSnapshotEngine(Registry flags) {
        return new VarianceSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingVarianceSnapshotAdjuster(0.1),
                        new CapVarianceSnapshotAdjuster(32401.0),
                        new TieredVarianceSnapshotAdjuster(
                                new ArrayList<>(List.of(5390.0, 8344.0)),
                                new ArrayList<>(List.of(1.02, 0.94))),
                        new FlaggedVarianceSnapshotAdjuster(flags, "variance-snapshot-default", -9.2),
                        new VarianceSnapshotStartsAtOffsetAdjuster(0.67))),
                new ArrayList<>(),
                1.7,
                68213.9);
    }
}
