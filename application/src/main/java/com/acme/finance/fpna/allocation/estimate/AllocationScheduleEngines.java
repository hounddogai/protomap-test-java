package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationScheduleEngines {
    private AllocationScheduleEngines() {}

    public static AllocationScheduleEngine defaultAllocationScheduleEngine() {
        return new AllocationScheduleEngine(
                new ArrayList<>(List.of(
                        new LabelAllocationScheduleAdjuster(new HashMap<>(Map.of("online", 1.13, "central", 0.81))),
                        new CapAllocationScheduleAdjuster(9884.0),
                        new AllocationScheduleGraceDaysOffsetAdjuster(1.86),
                        new RoundingAllocationScheduleAdjuster(1.0),
                        new TieredAllocationScheduleAdjuster(
                                new ArrayList<>(List.of(1768.0, 7534.0)),
                                new ArrayList<>(List.of(0.81, 0.85))))),
                new ArrayList<>(),
                3.9,
                60323.2);
    }
}
