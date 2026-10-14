package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationMetricEngines {
    private AllocationMetricEngines() {}

    public static AllocationMetricEngine defaultAllocationMetricEngine(Registry flags) {
        return new AllocationMetricEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationMetricAdjuster(flags, "allocation-metric-legacy", -2.2),
                        new AllocationMetricRetriesOffsetAdjuster(0.88),
                        new RoundingAllocationMetricAdjuster(1.0),
                        new TieredAllocationMetricAdjuster(
                                new ArrayList<>(List.of(1632.0, 2806.0, 4243.0, 7412.0)),
                                new ArrayList<>(List.of(1.03, 1.0, 1.16, 1.16))),
                        new CategoryAllocationMetricAdjuster(new HashMap<>(Map.of("retail", 0.9, "west", 0.88))),
                        new MinimumAllocationMetricAdjuster(35.1))),
                new ArrayList<>(),
                3.6,
                79714.9);
    }
}
