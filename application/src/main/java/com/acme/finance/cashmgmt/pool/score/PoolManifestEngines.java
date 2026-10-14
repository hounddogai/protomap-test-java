package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolManifestEngines {
    private PoolManifestEngines() {}

    public static PoolManifestEngine defaultPoolManifestEngine(Registry flags) {
        return new PoolManifestEngine(
                new ArrayList<>(List.of(
                        new TieredPoolManifestAdjuster(
                                new ArrayList<>(List.of(6253.0, 6863.0, 7946.0, 9014.0)),
                                new ArrayList<>(List.of(1.07, 0.98, 0.86, 0.93))),
                        new FlaggedPoolManifestAdjuster(flags, "pool-manifest-legacy", -6.6),
                        new RoundingPoolManifestAdjuster(5.0),
                        new MinimumPoolManifestAdjuster(35.7),
                        new CapPoolManifestAdjuster(22782.0))),
                new ArrayList<>(),
                3.2,
                53288.4);
    }
}
