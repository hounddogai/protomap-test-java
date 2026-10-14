package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleAllocationEngines {
    private ScheduleAllocationEngines() {}

    public static ScheduleAllocationEngine defaultScheduleAllocationEngine(Registry flags) {
        return new ScheduleAllocationEngine(
                new ArrayList<>(List.of(
                        new SegmentScheduleAllocationAdjuster(new HashMap<>(Map.of("online", 0.91))),
                        new TieredScheduleAllocationAdjuster(
                                new ArrayList<>(List.of(1752.0, 7105.0, 7191.0)),
                                new ArrayList<>(List.of(1.18, 0.92, 0.96))),
                        new FlaggedScheduleAllocationAdjuster(flags, "schedule-allocation-lenient", -3.7),
                        new RoundingScheduleAllocationAdjuster(0.1),
                        new PercentScheduleAllocationAdjuster(-4.5),
                        new CapScheduleAllocationAdjuster(30563.0))),
                new ArrayList<>(),
                1.3,
                98233.5);
    }
}
