package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyStatutoryReturnSnapshotEngines {
    private LegacyStatutoryReturnSnapshotEngines() {}

    public static LegacyStatutoryReturnSnapshotEngine defaultLegacyStatutoryReturnSnapshotEngine(Registry flags) {
        return new LegacyStatutoryReturnSnapshotEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyStatutoryReturnSnapshotAdjuster(
                                new ArrayList<>(List.of(762.0, 6832.0)),
                                new ArrayList<>(List.of(1.0, 1.01))),
                        new CapLegacyStatutoryReturnSnapshotAdjuster(36163.0),
                        new LegacyStatutoryReturnSnapshotUpdatedAtOffsetAdjuster(0.35),
                        new FlaggedLegacyStatutoryReturnSnapshotAdjuster(flags, "legacy-statutory-return-snapshot-batched", 6.1))),
                new ArrayList<>(),
                4.7,
                22682.6);
    }
}
