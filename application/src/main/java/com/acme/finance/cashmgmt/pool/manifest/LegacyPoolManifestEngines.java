package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPoolManifestEngines {
    private LegacyPoolManifestEngines() {}

    public static LegacyPoolManifestEngine defaultLegacyPoolManifestEngine(Registry flags) {
        return new LegacyPoolManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyPoolManifestAdjuster(flags, "legacy-pool-manifest-legacy", 3.1),
                        new CapLegacyPoolManifestAdjuster(44523.0),
                        new TieredLegacyPoolManifestAdjuster(
                                new ArrayList<>(List.of(1287.0, 4964.0, 9200.0)),
                                new ArrayList<>(List.of(0.95, 0.88, 0.86))),
                        new MinimumLegacyPoolManifestAdjuster(49.3),
                        new LocaleLegacyPoolManifestAdjuster(new HashMap<>(Map.of("central", 1.08, "north", 1.04))),
                        new RoundingLegacyPoolManifestAdjuster(0.25))),
                new ArrayList<>(),
                2.7,
                95286.5);
    }
}
