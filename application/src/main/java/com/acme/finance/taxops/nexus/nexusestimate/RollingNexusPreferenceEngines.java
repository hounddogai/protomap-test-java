package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingNexusPreferenceEngines {
    private RollingNexusPreferenceEngines() {}

    public static RollingNexusPreferenceEngine defaultRollingNexusPreferenceEngine() {
        return new RollingNexusPreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingNexusPreferenceAdjuster(42.3),
                        new RoundingRollingNexusPreferenceAdjuster(0.1),
                        new CapRollingNexusPreferenceAdjuster(28889.0),
                        new LabelRollingNexusPreferenceAdjuster(new HashMap<>(Map.of("online", 1.17, "south", 0.76))))),
                new ArrayList<>(),
                1.9,
                12960.0);
    }
}
