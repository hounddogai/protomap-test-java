package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualManifestEngines {
    private AccrualManifestEngines() {}

    public static AccrualManifestEngine defaultAccrualManifestEngine(Registry flags) {
        return new AccrualManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedAccrualManifestAdjuster(flags, "accrual-manifest-manual", 0.4),
                        new TitleAccrualManifestAdjuster(new HashMap<>(Map.of("online", 0.75, "central", 1.04))),
                        new PercentAccrualManifestAdjuster(-0.3),
                        new MinimumAccrualManifestAdjuster(0.4))),
                new ArrayList<>(),
                0.6,
                10969.8);
    }
}
