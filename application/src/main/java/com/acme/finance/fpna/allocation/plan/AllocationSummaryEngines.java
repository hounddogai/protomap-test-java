package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationSummaryEngines {
    private AllocationSummaryEngines() {}

    public static AllocationSummaryEngine defaultAllocationSummaryEngine(Registry flags) {
        return new AllocationSummaryEngine(
                new ArrayList<>(List.of(
                        new RoundingAllocationSummaryAdjuster(1.0),
                        new TieredAllocationSummaryAdjuster(
                                new ArrayList<>(List.of(304.0, 3898.0)),
                                new ArrayList<>(List.of(0.85, 0.86))),
                        new PercentAllocationSummaryAdjuster(22.0),
                        new CapAllocationSummaryAdjuster(11945.0),
                        new FlaggedAllocationSummaryAdjuster(flags, "allocation-summary-regional", 3.7))),
                new ArrayList<>(),
                0.7,
                32578.4);
    }
}
