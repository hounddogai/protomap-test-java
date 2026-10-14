package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationBaselineEngines {
    private AllocationBaselineEngines() {}

    public static AllocationBaselineEngine defaultAllocationBaselineEngine(Registry flags) {
        return new AllocationBaselineEngine(
                new ArrayList<>(List.of(
                        new ChannelAllocationBaselineAdjuster(
                                new HashMap<>(Map.of("online", 1.14, "east", 1.12, "retail", 0.86))),
                        new RoundingAllocationBaselineAdjuster(0.25),
                        new TieredAllocationBaselineAdjuster(
                                new ArrayList<>(List.of(4885.0, 6315.0, 6555.0)),
                                new ArrayList<>(List.of(1.17, 0.85, 0.93))),
                        new FlaggedAllocationBaselineAdjuster(flags, "allocation-baseline-batched", -3.9),
                        new PercentAllocationBaselineAdjuster(18.9),
                        new MinimumAllocationBaselineAdjuster(10.8))),
                new ArrayList<>(),
                2.0,
                3633.0);
    }
}
