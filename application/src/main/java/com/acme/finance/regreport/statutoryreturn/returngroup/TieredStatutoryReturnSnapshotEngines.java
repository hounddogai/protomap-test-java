package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredStatutoryReturnSnapshotEngines {
    private TieredStatutoryReturnSnapshotEngines() {}

    public static TieredStatutoryReturnSnapshotEngine defaultTieredStatutoryReturnSnapshotEngine(Registry flags) {
        return new TieredStatutoryReturnSnapshotEngine(
                new ArrayList<>(List.of(
                        new CapTieredStatutoryReturnSnapshotAdjuster(41136.0),
                        new PercentTieredStatutoryReturnSnapshotAdjuster(-17.2),
                        new FlaggedTieredStatutoryReturnSnapshotAdjuster(
                                flags,
                                "tiered-statutory-return-snapshot-default",
                                -5.4),
                        new RoundingTieredStatutoryReturnSnapshotAdjuster(0.05),
                        new TieredStatutoryReturnSnapshotRevisionOffsetAdjuster(1.02))),
                new ArrayList<>(),
                0.4,
                2757.5);
    }
}
