package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationCheckpointEngines {
    private AllocationCheckpointEngines() {}

    public static AllocationCheckpointEngine defaultAllocationCheckpointEngine(Registry flags) {
        return new AllocationCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentAllocationCheckpointAdjuster(16.9),
                        new TieredAllocationCheckpointAdjuster(
                                new ArrayList<>(List.of(1267.0, 5002.0, 7553.0)),
                                new ArrayList<>(List.of(0.83, 0.88, 1.19))),
                        new FlaggedAllocationCheckpointAdjuster(flags, "allocation-checkpoint-strict", 6.6))),
                new ArrayList<>(),
                2.4,
                66122.8);
    }
}
