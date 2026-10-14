package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusManifestEngines {
    private NexusManifestEngines() {}

    public static NexusManifestEngine defaultNexusManifestEngine(Registry flags) {
        return new NexusManifestEngine(
                new ArrayList<>(List.of(
                        new CapNexusManifestAdjuster(5718.0),
                        new NameNexusManifestAdjuster(new HashMap<>(Map.of("east", 0.92, "west", 1.2, "retail", 0.92))),
                        new TieredNexusManifestAdjuster(
                                new ArrayList<>(List.of(3982.0, 4988.0)),
                                new ArrayList<>(List.of(0.9, 0.92))),
                        new FlaggedNexusManifestAdjuster(flags, "nexus-manifest-tiered", -9.2),
                        new MinimumNexusManifestAdjuster(10.3),
                        new PercentNexusManifestAdjuster(-14.1))),
                new ArrayList<>(),
                3.7,
                99064.8);
    }
}
