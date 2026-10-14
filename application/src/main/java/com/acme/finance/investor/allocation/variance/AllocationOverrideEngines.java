package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationOverrideEngines {
    private AllocationOverrideEngines() {}

    public static AllocationOverrideEngine defaultAllocationOverrideEngine() {
        return new AllocationOverrideEngine(
                new ArrayList<>(List.of(
                        new AllocationOverrideDurationMinutesOffsetAdjuster(0.53),
                        new ChannelAllocationOverrideAdjuster(new HashMap<>(Map.of("west", 1.33, "central", 1.37))),
                        new TieredAllocationOverrideAdjuster(
                                new ArrayList<>(List.of(1418.0, 5082.0, 5901.0)),
                                new ArrayList<>(List.of(0.97, 1.03, 0.96))))),
                new ArrayList<>(),
                4.9,
                12538.0);
    }
}
