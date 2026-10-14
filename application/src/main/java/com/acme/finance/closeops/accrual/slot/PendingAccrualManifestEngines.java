package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingAccrualManifestEngines {
    private PendingAccrualManifestEngines() {}

    public static PendingAccrualManifestEngine defaultPendingAccrualManifestEngine(Registry flags) {
        return new PendingAccrualManifestEngine(
                new ArrayList<>(List.of(
                        new TitlePendingAccrualManifestAdjuster(new HashMap<>(Map.of("west", 0.97, "central", 0.93))),
                        new TieredPendingAccrualManifestAdjuster(
                                new ArrayList<>(List.of(1872.0, 6159.0, 7522.0)),
                                new ArrayList<>(List.of(0.92, 0.9, 1.07))),
                        new FlaggedPendingAccrualManifestAdjuster(flags, "pending-accrual-manifest-weighted", -8.1),
                        new PercentPendingAccrualManifestAdjuster(-23.1))),
                new ArrayList<>(),
                4.0,
                20150.6);
    }
}
