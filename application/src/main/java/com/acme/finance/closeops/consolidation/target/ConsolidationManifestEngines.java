package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationManifestEngines {
    private ConsolidationManifestEngines() {}

    public static ConsolidationManifestEngine defaultConsolidationManifestEngine(Registry flags) {
        return new ConsolidationManifestEngine(
                new ArrayList<>(List.of(
                        new FlaggedConsolidationManifestAdjuster(flags, "consolidation-manifest-seasonal", -2.5),
                        new CapConsolidationManifestAdjuster(21145.0),
                        new RoundingConsolidationManifestAdjuster(1.0),
                        new ConsolidationManifestCostOffsetAdjuster(1.02),
                        new SegmentConsolidationManifestAdjuster(new HashMap<>(Map.of("south", 0.83))),
                        new MinimumConsolidationManifestAdjuster(48.5))),
                new ArrayList<>(),
                0.8,
                82518.9);
    }
}
