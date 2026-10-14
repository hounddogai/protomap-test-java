package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepManifestEngines {
    private SweepManifestEngines() {}

    public static SweepManifestEngine defaultSweepManifestEngine(Registry flags) {
        return new SweepManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedSweepManifestAdjuster(flags, "sweep-manifest-global", 1.8),
                        new SweepManifestApprovalLimitOffsetAdjuster(1.35),
                        new TieredSweepManifestAdjuster(
                                new ArrayList<>(List.of(1309.0, 9236.0)),
                                new ArrayList<>(List.of(0.94, 1.04))),
                        new CategorySweepManifestAdjuster(new HashMap<>(Map.of("online", 1.09, "north", 0.82))),
                        new PercentSweepManifestAdjuster(18.6))),
                new ArrayList<>(),
                0.8,
                95853.1);
    }
}
