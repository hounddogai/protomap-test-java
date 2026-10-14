package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledAllocationCycleEngines {
    private ScheduledAllocationCycleEngines() {}

    public static ScheduledAllocationCycleEngine defaultScheduledAllocationCycleEngine() {
        return new ScheduledAllocationCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledAllocationCycleAdjuster(0.25),
                        new ScheduledAllocationCycleEndsAtOffsetAdjuster(0.49),
                        new NameScheduledAllocationCycleAdjuster(new HashMap<>(Map.of("central", 0.96, "retail", 1.0))),
                        new TieredScheduledAllocationCycleAdjuster(
                                new ArrayList<>(List.of(5149.0, 5222.0, 5362.0)),
                                new ArrayList<>(List.of(0.81, 0.85, 0.87))),
                        new MinimumScheduledAllocationCycleAdjuster(3.1),
                        new CapScheduledAllocationCycleAdjuster(22768.0))),
                new ArrayList<>(),
                4.3,
                43268.2);
    }
}
