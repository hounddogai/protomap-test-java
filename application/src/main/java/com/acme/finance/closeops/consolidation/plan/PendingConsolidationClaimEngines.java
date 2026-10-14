package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingConsolidationClaimEngines {
    private PendingConsolidationClaimEngines() {}

    public static PendingConsolidationClaimEngine defaultPendingConsolidationClaimEngine() {
        return new PendingConsolidationClaimEngine(
                new ArrayList<>(List.of(
                        new NamePendingConsolidationClaimAdjuster(new HashMap<>(Map.of("north", 1.07, "west", 1.34))),
                        new RoundingPendingConsolidationClaimAdjuster(0.25),
                        new TieredPendingConsolidationClaimAdjuster(
                                new ArrayList<>(List.of(4426.0, 9467.0)),
                                new ArrayList<>(List.of(0.87, 1.1))),
                        new MinimumPendingConsolidationClaimAdjuster(10.5),
                        new PendingConsolidationClaimDiscountOffsetAdjuster(1.94),
                        new CapPendingConsolidationClaimAdjuster(21036.0))),
                new ArrayList<>(),
                4.3,
                35166.1);
    }
}
