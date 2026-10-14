package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultNexusThresholdEngines {
    private DefaultNexusThresholdEngines() {}

    public static DefaultNexusThresholdEngine defaultDefaultNexusThresholdEngine(Registry flags) {
        return new DefaultNexusThresholdEngine(
                new ArrayList<>(List.of(
                        new LabelDefaultNexusThresholdAdjuster(new HashMap<>(Map.of("retail", 1.1))),
                        new TieredDefaultNexusThresholdAdjuster(
                                new ArrayList<>(List.of(561.0, 4094.0, 8139.0, 9388.0)),
                                new ArrayList<>(List.of(0.92, 1.06, 1.06, 1.08))),
                        new DefaultNexusThresholdExposureOffsetAdjuster(0.58),
                        new RoundingDefaultNexusThresholdAdjuster(0.5),
                        new FlaggedDefaultNexusThresholdAdjuster(flags, "default-nexus-threshold-pending", 7.8),
                        new MinimumDefaultNexusThresholdAdjuster(30.5))),
                new ArrayList<>(),
                0.4,
                94602.2);
    }
}
