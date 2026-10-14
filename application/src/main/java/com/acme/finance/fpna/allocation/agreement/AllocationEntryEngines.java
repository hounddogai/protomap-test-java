package com.acme.finance.fpna.allocation.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationEntryEngines {
    private AllocationEntryEngines() {}

    public static AllocationEntryEngine defaultAllocationEntryEngine(Registry flags) {
        return new AllocationEntryEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationEntryAdjuster(flags, "allocation-entry-default", -7.6),
                        new MinimumAllocationEntryAdjuster(3.7),
                        new CapAllocationEntryAdjuster(23176.0),
                        new PercentAllocationEntryAdjuster(-7.6),
                        new TitleAllocationEntryAdjuster(new HashMap<>(Map.of("east", 0.9, "central", 0.82, "south", 0.86))),
                        new RoundingAllocationEntryAdjuster(1.0))),
                new ArrayList<>(),
                1.3,
                53083.9);
    }
}
