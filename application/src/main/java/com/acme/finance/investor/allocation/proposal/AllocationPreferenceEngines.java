package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationPreferenceEngines {
    private AllocationPreferenceEngines() {}

    public static AllocationPreferenceEngine defaultAllocationPreferenceEngine(Registry flags) {
        return new AllocationPreferenceEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationPreferenceAdjuster(flags, "allocation-preference-rolling", 0.2),
                        new TieredAllocationPreferenceAdjuster(
                                new ArrayList<>(List.of(3931.0, 9038.0)),
                                new ArrayList<>(List.of(0.84, 1.01))),
                        new CategoryAllocationPreferenceAdjuster(new HashMap<>(Map.of("central", 0.96, "south", 1.05))))),
                new ArrayList<>(),
                4.5,
                55265.4);
    }
}
