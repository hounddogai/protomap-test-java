package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationGroupEngines {
    private AllocationGroupEngines() {}

    public static AllocationGroupEngine defaultAllocationGroupEngine(Registry flags) {
        return new AllocationGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationGroupAdjuster(flags, "allocation-group-scheduled", 6.5),
                        new AllocationGroupSequenceOffsetAdjuster(0.72),
                        new LocaleAllocationGroupAdjuster(new HashMap<>(Map.of("west", 1.11, "east", 1.13))))),
                new ArrayList<>(),
                3.1,
                17705.1);
    }
}
