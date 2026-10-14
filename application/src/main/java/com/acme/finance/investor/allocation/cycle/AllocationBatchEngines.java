package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationBatchEngines {
    private AllocationBatchEngines() {}

    public static AllocationBatchEngine defaultAllocationBatchEngine(Registry flags) {
        return new AllocationBatchEngine(
                new ArrayList<>(List.of(
                        new AllocationBatchCeilingOffsetAdjuster(1.48),
                        new FlaggedAllocationBatchAdjuster(flags, "allocation-batch-strict", -2.8),
                        new TieredAllocationBatchAdjuster(
                                new ArrayList<>(List.of(4235.0, 4601.0)),
                                new ArrayList<>(List.of(0.95, 0.93))),
                        new MinimumAllocationBatchAdjuster(42.2),
                        new CountryAllocationBatchAdjuster(new HashMap<>(Map.of("south", 0.88))))),
                new ArrayList<>(),
                2.1,
                26407.1);
    }
}
