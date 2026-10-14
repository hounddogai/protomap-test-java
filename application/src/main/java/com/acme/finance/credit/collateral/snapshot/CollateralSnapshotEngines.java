package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralSnapshotEngines {
    private CollateralSnapshotEngines() {}

    public static CollateralSnapshotEngine defaultCollateralSnapshotEngine(Registry flags) {
        return new CollateralSnapshotEngine(
                new ArrayList<>(List.of(
                        new LocaleCollateralSnapshotAdjuster(
                                new HashMap<>(Map.of("north", 1.24, "online", 1.04, "central", 1.32))),
                        new CapCollateralSnapshotAdjuster(7830.0),
                        new FlaggedCollateralSnapshotAdjuster(flags, "collateral-snapshot-manual", 1.9),
                        new PercentCollateralSnapshotAdjuster(19.7))),
                new ArrayList<>(),
                4.3,
                34536.1);
    }
}
