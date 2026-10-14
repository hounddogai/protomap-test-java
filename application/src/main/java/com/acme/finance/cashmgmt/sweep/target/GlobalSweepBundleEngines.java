package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepBundleEngines {
    private GlobalSweepBundleEngines() {}

    public static GlobalSweepBundleEngine defaultGlobalSweepBundleEngine(Registry flags) {
        return new GlobalSweepBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalSweepBundleAdjuster(19.4),
                        new PercentGlobalSweepBundleAdjuster(11.9),
                        new TieredGlobalSweepBundleAdjuster(
                                new ArrayList<>(List.of(2416.0, 4624.0, 5589.0)),
                                new ArrayList<>(List.of(1.0, 1.19, 1.18))),
                        new RoundingGlobalSweepBundleAdjuster(1.0),
                        new FlaggedGlobalSweepBundleAdjuster(flags, "global-sweep-bundle-global", -1.7))),
                new ArrayList<>(),
                1.2,
                49987.7);
    }
}
