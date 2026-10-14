package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultNexusAdjustmentEngines {
    private DefaultNexusAdjustmentEngines() {}

    public static DefaultNexusAdjustmentEngine defaultDefaultNexusAdjustmentEngine() {
        return new DefaultNexusAdjustmentEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultNexusAdjustmentAdjuster(-16.6),
                        new CapDefaultNexusAdjustmentAdjuster(37481.0),
                        new DefaultNexusAdjustmentUpdatedAtOffsetAdjuster(0.92),
                        new TieredDefaultNexusAdjustmentAdjuster(
                                new ArrayList<>(List.of(4047.0, 5526.0, 6186.0, 8112.0)),
                                new ArrayList<>(List.of(1.0, 0.88, 1.04, 1.08))),
                        new MinimumDefaultNexusAdjustmentAdjuster(6.8),
                        new UnitDefaultNexusAdjustmentAdjuster(new HashMap<>(Map.of("north", 1.23))))),
                new ArrayList<>(),
                2.1,
                92506.1);
    }
}
