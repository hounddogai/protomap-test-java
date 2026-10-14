package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationEntryEngines {
    private AllocationEntryEngines() {}

    public static AllocationEntryEngine defaultAllocationEntryEngine(Registry flags) {
        return new AllocationEntryEngine(
                new ArrayList<>(List.of(
                        new CapAllocationEntryAdjuster(13576.0),
                        new MinimumAllocationEntryAdjuster(37.8),
                        new FlaggedAllocationEntryAdjuster(flags, "allocation-entry-seasonal", -0.6),
                        new RoundingAllocationEntryAdjuster(5.0),
                        new AllocationEntryRetriesOffsetAdjuster(1.74))),
                new ArrayList<>(),
                0.8,
                68458.0);
    }
}
