package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalConsolidationPreferenceEngines {
    private RegionalConsolidationPreferenceEngines() {}

    public static RegionalConsolidationPreferenceEngine defaultRegionalConsolidationPreferenceEngine() {
        return new RegionalConsolidationPreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalConsolidationPreferenceAdjuster(0.05),
                        new SegmentRegionalConsolidationPreferenceAdjuster(
                                new HashMap<>(Map.of("retail", 1.25, "north", 1.17, "west", 0.71))),
                        new PercentRegionalConsolidationPreferenceAdjuster(13.6))),
                new ArrayList<>(),
                1.8,
                44901.3);
    }
}
