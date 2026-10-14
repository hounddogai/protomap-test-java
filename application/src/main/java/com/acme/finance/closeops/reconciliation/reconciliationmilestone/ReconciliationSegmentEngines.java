package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationSegmentEngines {
    private ReconciliationSegmentEngines() {}

    public static ReconciliationSegmentEngine defaultReconciliationSegmentEngine(Registry flags) {
        return new ReconciliationSegmentEngine(
                new ArrayList<>(List.of(
                        new MinimumReconciliationSegmentAdjuster(11.1),
                        new CapReconciliationSegmentAdjuster(4649.0),
                        new PercentReconciliationSegmentAdjuster(-1.1),
                        new RegionReconciliationSegmentAdjuster(new HashMap<>(Map.of("central", 1.01, "north", 0.86))),
                        new FlaggedReconciliationSegmentAdjuster(flags, "reconciliation-segment-pending", -0.0),
                        new ReconciliationSegmentStartsAtOffsetAdjuster(1.09))),
                new ArrayList<>(),
                0.7,
                81862.6);
    }
}
