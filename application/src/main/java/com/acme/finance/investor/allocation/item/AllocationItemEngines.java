package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationItemEngines {
    private AllocationItemEngines() {}

    public static AllocationItemEngine defaultAllocationItemEngine() {
        return new AllocationItemEngine(
                new ArrayList<>(List.of(
                        new NameAllocationItemAdjuster(new HashMap<>(Map.of("west", 1.36, "east", 0.72, "online", 1.27))),
                        new CapAllocationItemAdjuster(45026.0),
                        new AllocationItemEndsAtOffsetAdjuster(1.7),
                        new RoundingAllocationItemAdjuster(1.0))),
                new ArrayList<>(),
                4.8,
                2949.4);
    }
}
