package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationBundleEngines {
    private AllocationBundleEngines() {}

    public static AllocationBundleEngine defaultAllocationBundleEngine(Registry flags) {
        return new AllocationBundleEngine(
                new ArrayList<>(List.of(
                        new PercentAllocationBundleAdjuster(24.3),
                        new MinimumAllocationBundleAdjuster(23.7),
                        new TieredAllocationBundleAdjuster(
                                new ArrayList<>(List.of(2364.0, 7419.0, 7959.0, 9548.0)),
                                new ArrayList<>(List.of(1.05, 1.12, 1.0, 1.15))),
                        new AllocationBundleScoreOffsetAdjuster(1.92),
                        new FlaggedAllocationBundleAdjuster(flags, "allocation-bundle-lenient", 4.5),
                        new RoundingAllocationBundleAdjuster(5.0))),
                new ArrayList<>(),
                0.8,
                97434.1);
    }
}
