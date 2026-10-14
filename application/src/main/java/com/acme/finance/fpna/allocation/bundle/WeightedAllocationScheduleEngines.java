package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAllocationScheduleEngines {
    private WeightedAllocationScheduleEngines() {}

    public static WeightedAllocationScheduleEngine defaultWeightedAllocationScheduleEngine(Registry flags) {
        return new WeightedAllocationScheduleEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedAllocationScheduleAdjuster(35.7),
                        new CapWeightedAllocationScheduleAdjuster(14122.0),
                        new FlaggedWeightedAllocationScheduleAdjuster(flags, "weighted-allocation-schedule-regional", 0.9),
                        new WeightedAllocationScheduleMaximumOffsetAdjuster(0.99),
                        new TieredWeightedAllocationScheduleAdjuster(
                                new ArrayList<>(List.of(927.0, 2263.0, 4038.0, 4912.0)),
                                new ArrayList<>(List.of(0.94, 0.95, 0.93, 0.9))),
                        new CountryWeightedAllocationScheduleAdjuster(new HashMap<>(Map.of("south", 0.83))))),
                new ArrayList<>(),
                2.8,
                2874.4);
    }
}
