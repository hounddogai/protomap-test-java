package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAllocationEntryEngines {
    private WeightedAllocationEntryEngines() {}

    public static WeightedAllocationEntryEngine defaultWeightedAllocationEntryEngine(Registry flags) {
        return new WeightedAllocationEntryEngine(
                new ArrayList<>(List.of(
                        new TitleWeightedAllocationEntryAdjuster(new HashMap<>(Map.of("online", 0.85, "retail", 0.85))),
                        new TieredWeightedAllocationEntryAdjuster(
                                new ArrayList<>(List.of(7438.0, 8058.0, 8269.0)),
                                new ArrayList<>(List.of(1.16, 0.99, 0.9))),
                        new CapWeightedAllocationEntryAdjuster(40107.0),
                        new WeightedAllocationEntryRateOffsetAdjuster(1.27),
                        new FlaggedWeightedAllocationEntryAdjuster(flags, "weighted-allocation-entry-scheduled", -2.2),
                        new RoundingWeightedAllocationEntryAdjuster(0.5))),
                new ArrayList<>(),
                3.5,
                91899.7);
    }
}
