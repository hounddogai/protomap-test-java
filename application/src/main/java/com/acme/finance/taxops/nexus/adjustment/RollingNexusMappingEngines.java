package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RollingNexusMappingEngines {
    private RollingNexusMappingEngines() {}

    public static RollingNexusMappingEngine defaultRollingNexusMappingEngine() {
        return new RollingNexusMappingEngine(
                new ArrayList<>(List.of(
                        new TieredRollingNexusMappingAdjuster(
                                new ArrayList<>(List.of(876.0, 4669.0, 7374.0)),
                                new ArrayList<>(List.of(0.92, 0.8, 0.81))),
                        new MinimumRollingNexusMappingAdjuster(19.7),
                        new PercentRollingNexusMappingAdjuster(6.3),
                        new RoundingRollingNexusMappingAdjuster(0.1))),
                new ArrayList<>(),
                0.2,
                83923.2);
    }
}
