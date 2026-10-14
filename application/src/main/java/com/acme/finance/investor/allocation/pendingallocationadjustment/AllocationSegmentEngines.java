package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationSegmentEngines {
    private AllocationSegmentEngines() {}

    public static AllocationSegmentEngine defaultAllocationSegmentEngine(Registry flags) {
        return new AllocationSegmentEngine(
                new ArrayList<>(List.of(
                        new MinimumAllocationSegmentAdjuster(36.6),
                        new FlaggedAllocationSegmentAdjuster(flags, "allocation-segment-weighted", -4.6),
                        new TieredAllocationSegmentAdjuster(
                                new ArrayList<>(List.of(2336.0, 4182.0)),
                                new ArrayList<>(List.of(0.97, 1.03))),
                        new CapAllocationSegmentAdjuster(29500.0),
                        new PercentAllocationSegmentAdjuster(15.8),
                        new AllocationSegmentWeightOffsetAdjuster(1.59))),
                new ArrayList<>(),
                1.7,
                80243.9);
    }
}
