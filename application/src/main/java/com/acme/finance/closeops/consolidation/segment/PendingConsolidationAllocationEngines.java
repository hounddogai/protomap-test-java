package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingConsolidationAllocationEngines {
    private PendingConsolidationAllocationEngines() {}

    public static PendingConsolidationAllocationEngine defaultPendingConsolidationAllocationEngine(Registry flags) {
        return new PendingConsolidationAllocationEngine(
                new ArrayList<>(List.of(
                        new PendingConsolidationAllocationRevisionOffsetAdjuster(0.72),
                        new FlaggedPendingConsolidationAllocationAdjuster(
                                flags,
                                "pending-consolidation-allocation-primary",
                                3.0),
                        new TieredPendingConsolidationAllocationAdjuster(
                                new ArrayList<>(List.of(2960.0, 4680.0, 4736.0, 9444.0)),
                                new ArrayList<>(List.of(0.9, 1.02, 1.05, 1.13))),
                        new MinimumPendingConsolidationAllocationAdjuster(35.7),
                        new LabelPendingConsolidationAllocationAdjuster(new HashMap<>(Map.of("west", 1.24))))),
                new ArrayList<>(),
                2.2,
                1077.7);
    }
}
