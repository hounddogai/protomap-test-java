package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationDigestEngines {
    private AllocationDigestEngines() {}

    public static AllocationDigestEngine defaultAllocationDigestEngine(Registry flags) {
        return new AllocationDigestEngine(
                new ArrayList<>(List.of(
                        new CapAllocationDigestAdjuster(35491.0),
                        new PercentAllocationDigestAdjuster(-17.4),
                        new AllocationDigestGraceDaysOffsetAdjuster(1.84),
                        new FlaggedAllocationDigestAdjuster(flags, "allocation-digest-default", 6.3))),
                new ArrayList<>(),
                0.4,
                65621.8);
    }
}
