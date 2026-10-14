package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredNexusEstimateEngines {
    private TieredNexusEstimateEngines() {}

    public static TieredNexusEstimateEngine defaultTieredNexusEstimateEngine(Registry flags) {
        return new TieredNexusEstimateEngine(
                new ArrayList<>(List.of(
                        new SegmentTieredNexusEstimateAdjuster(
                                new HashMap<>(Map.of("retail", 1.13, "north", 1.38, "south", 1.32))),
                        new FlaggedTieredNexusEstimateAdjuster(flags, "tiered-nexus-estimate-tiered", -9.1),
                        new TieredNexusEstimateAttemptsOffsetAdjuster(1.59),
                        new CapTieredNexusEstimateAdjuster(47414.0),
                        new PercentTieredNexusEstimateAdjuster(-12.1),
                        new TieredTieredNexusEstimateAdjuster(
                                new ArrayList<>(List.of(588.0, 3031.0, 3670.0, 8711.0)),
                                new ArrayList<>(List.of(1.05, 0.83, 0.92, 0.9))))),
                new ArrayList<>(),
                4.7,
                77859.6);
    }
}
