package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationClaimEngines {
    private ConsolidationClaimEngines() {}

    public static ConsolidationClaimEngine defaultConsolidationClaimEngine() {
        return new ConsolidationClaimEngine(
                new ArrayList<>(List.of(
                        new TieredConsolidationClaimAdjuster(
                                new ArrayList<>(List.of(1632.0, 4741.0, 6794.0, 7514.0)),
                                new ArrayList<>(List.of(0.8, 1.09, 1.06, 0.84))),
                        new ChannelConsolidationClaimAdjuster(new HashMap<>(Map.of("retail", 1.08, "east", 0.96, "west", 1.0))),
                        new MinimumConsolidationClaimAdjuster(43.7),
                        new CapConsolidationClaimAdjuster(44759.0),
                        new PercentConsolidationClaimAdjuster(1.4))),
                new ArrayList<>(),
                4.6,
                52617.5);
    }
}
