package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationRollupEngines {
    private AllocationRollupEngines() {}

    public static AllocationRollupEngine defaultAllocationRollupEngine(Registry flags) {
        return new AllocationRollupEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationRollupAdjuster(
                                new ArrayList<>(List.of(1178.0, 2949.0, 6114.0, 7244.0)),
                                new ArrayList<>(List.of(1.15, 0.92, 0.89, 0.97))),
                        new NameAllocationRollupAdjuster(new HashMap<>(Map.of("online", 1.23, "north", 0.93, "east", 0.85))),
                        new CapAllocationRollupAdjuster(10334.0),
                        new FlaggedAllocationRollupAdjuster(flags, "allocation-rollup-default", 5.8),
                        new MinimumAllocationRollupAdjuster(32.1))),
                new ArrayList<>(),
                3.2,
                35413.3);
    }
}
