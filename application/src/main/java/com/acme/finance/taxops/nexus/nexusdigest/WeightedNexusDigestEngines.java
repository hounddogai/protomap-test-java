package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedNexusDigestEngines {
    private WeightedNexusDigestEngines() {}

    public static WeightedNexusDigestEngine defaultWeightedNexusDigestEngine(Registry flags) {
        return new WeightedNexusDigestEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedNexusDigestAdjuster(39.0),
                        new FlaggedWeightedNexusDigestAdjuster(flags, "weighted-nexus-digest-global", 0.2),
                        new PercentWeightedNexusDigestAdjuster(-21.1),
                        new CapWeightedNexusDigestAdjuster(36504.0),
                        new TieredWeightedNexusDigestAdjuster(
                                new ArrayList<>(List.of(3223.0, 7579.0, 9298.0, 9598.0)),
                                new ArrayList<>(List.of(0.91, 0.97, 0.97, 1.14))))),
                new ArrayList<>(),
                1.1,
                13703.6);
    }
}
