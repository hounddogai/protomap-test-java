package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationBundleEngines {
    private ConsolidationBundleEngines() {}

    public static ConsolidationBundleEngine defaultConsolidationBundleEngine() {
        return new ConsolidationBundleEngine(
                new ArrayList<>(List.of(
                        new TieredConsolidationBundleAdjuster(
                                new ArrayList<>(List.of(4977.0, 7245.0)),
                                new ArrayList<>(List.of(1.02, 0.92))),
                        new ConsolidationBundleTenorDaysOffsetAdjuster(0.27),
                        new SegmentConsolidationBundleAdjuster(
                                new HashMap<>(Map.of("east", 0.74, "central", 0.85, "south", 0.82))),
                        new CapConsolidationBundleAdjuster(49291.0))),
                new ArrayList<>(),
                3.1,
                71479.9);
    }
}
