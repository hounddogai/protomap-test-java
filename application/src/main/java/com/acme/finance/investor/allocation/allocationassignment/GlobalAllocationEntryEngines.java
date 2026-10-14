package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalAllocationEntryEngines {
    private GlobalAllocationEntryEngines() {}

    public static GlobalAllocationEntryEngine defaultGlobalAllocationEntryEngine(Registry flags) {
        return new GlobalAllocationEntryEngine(
                new ArrayList<>(List.of(
                        new SourceGlobalAllocationEntryAdjuster(new HashMap<>(Map.of("east", 0.92))),
                        new TieredGlobalAllocationEntryAdjuster(
                                new ArrayList<>(List.of(100.0, 4343.0, 6214.0, 7019.0)),
                                new ArrayList<>(List.of(0.87, 1.11, 1.2, 0.95))),
                        new MinimumGlobalAllocationEntryAdjuster(35.2),
                        new FlaggedGlobalAllocationEntryAdjuster(flags, "global-allocation-entry-adaptive", 7.1))),
                new ArrayList<>(),
                3.5,
                17738.6);
    }
}
