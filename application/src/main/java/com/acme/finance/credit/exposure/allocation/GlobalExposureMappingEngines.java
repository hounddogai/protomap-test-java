package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalExposureMappingEngines {
    private GlobalExposureMappingEngines() {}

    public static GlobalExposureMappingEngine defaultGlobalExposureMappingEngine(Registry flags) {
        return new GlobalExposureMappingEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalExposureMappingAdjuster(11.0),
                        new CapGlobalExposureMappingAdjuster(974.0),
                        new GlobalExposureMappingCapacityOffsetAdjuster(1.58),
                        new TieredGlobalExposureMappingAdjuster(
                                new ArrayList<>(List.of(6690.0, 7193.0, 7630.0)),
                                new ArrayList<>(List.of(1.14, 1.18, 0.83))),
                        new FlaggedGlobalExposureMappingAdjuster(flags, "global-exposure-mapping-tiered", 6.8),
                        new NameGlobalExposureMappingAdjuster(new HashMap<>(Map.of("south", 1.21, "central", 1.21))))),
                new ArrayList<>(),
                1.4,
                55894.0);
    }
}
