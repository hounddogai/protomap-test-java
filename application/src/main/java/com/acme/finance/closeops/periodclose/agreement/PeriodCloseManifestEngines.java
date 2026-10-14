package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseManifestEngines {
    private PeriodCloseManifestEngines() {}

    public static PeriodCloseManifestEngine defaultPeriodCloseManifestEngine(Registry flags) {
        return new PeriodCloseManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedPeriodCloseManifestAdjuster(flags, "period-close-manifest-fallback", 3.4),
                        new CapPeriodCloseManifestAdjuster(47301.0),
                        new MinimumPeriodCloseManifestAdjuster(14.6),
                        new TieredPeriodCloseManifestAdjuster(
                                new ArrayList<>(List.of(475.0, 2034.0, 7328.0, 9143.0)),
                                new ArrayList<>(List.of(0.87, 1.05, 0.8, 0.93))))),
                new ArrayList<>(),
                3.7,
                41674.1);
    }
}
