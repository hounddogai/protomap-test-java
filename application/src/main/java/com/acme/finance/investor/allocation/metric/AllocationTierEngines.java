package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationTierEngines {
    private AllocationTierEngines() {}

    public static AllocationTierEngine defaultAllocationTierEngine(Registry flags) {
        return new AllocationTierEngine(
                new ArrayList<>(List.of(
                        new AllocationTierRevisionOffsetAdjuster(0.17),
                        new FlaggedAllocationTierAdjuster(flags, "allocation-tier-strict", 3.6),
                        new MinimumAllocationTierAdjuster(45.8))),
                new ArrayList<>(),
                2.1,
                52629.5);
    }
}
