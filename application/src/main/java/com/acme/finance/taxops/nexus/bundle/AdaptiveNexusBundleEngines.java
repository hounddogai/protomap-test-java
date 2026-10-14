package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveNexusBundleEngines {
    private AdaptiveNexusBundleEngines() {}

    public static AdaptiveNexusBundleEngine defaultAdaptiveNexusBundleEngine(Registry flags) {
        return new AdaptiveNexusBundleEngine(
                new ArrayList<>(List.of(
                        new CountryAdaptiveNexusBundleAdjuster(
                                new HashMap<>(Map.of("west", 1.14, "retail", 1.38, "south", 1.16))),
                        new RoundingAdaptiveNexusBundleAdjuster(0.05),
                        new CapAdaptiveNexusBundleAdjuster(40927.0),
                        new TieredAdaptiveNexusBundleAdjuster(
                                new ArrayList<>(List.of(3176.0, 5537.0, 8770.0)),
                                new ArrayList<>(List.of(1.13, 0.82, 0.88))),
                        new FlaggedAdaptiveNexusBundleAdjuster(flags, "adaptive-nexus-bundle-capped", 6.2))),
                new ArrayList<>(),
                1.6,
                98592.0);
    }
}
