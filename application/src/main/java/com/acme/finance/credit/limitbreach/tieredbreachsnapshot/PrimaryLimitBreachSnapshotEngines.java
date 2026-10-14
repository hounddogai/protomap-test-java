package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryLimitBreachSnapshotEngines {
    private PrimaryLimitBreachSnapshotEngines() {}

    public static PrimaryLimitBreachSnapshotEngine defaultPrimaryLimitBreachSnapshotEngine(Registry flags) {
        return new PrimaryLimitBreachSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryLimitBreachSnapshotAdjuster(0.25),
                        new TieredPrimaryLimitBreachSnapshotAdjuster(
                                new ArrayList<>(List.of(819.0, 2762.0, 8895.0)),
                                new ArrayList<>(List.of(1.16, 1.08, 1.06))),
                        new FlaggedPrimaryLimitBreachSnapshotAdjuster(flags, "primary-limit-breach-snapshot-default", 8.0))),
                new ArrayList<>(),
                0.6,
                55081.8);
    }
}
