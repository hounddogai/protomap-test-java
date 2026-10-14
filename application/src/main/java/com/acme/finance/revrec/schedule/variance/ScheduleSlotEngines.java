package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleSlotEngines {
    private ScheduleSlotEngines() {}

    public static ScheduleSlotEngine defaultScheduleSlotEngine(Registry flags) {
        return new ScheduleSlotEngine(
                new ArrayList<>(List.of(
                        new PercentScheduleSlotAdjuster(-1.3),
                        new TieredScheduleSlotAdjuster(
                                new ArrayList<>(List.of(366.0, 1730.0, 5518.0)),
                                new ArrayList<>(List.of(1.08, 0.85, 0.91))),
                        new ScheduleSlotUpdatedAtOffsetAdjuster(0.72),
                        new SourceScheduleSlotAdjuster(new HashMap<>(Map.of("south", 0.88, "central", 0.86))),
                        new RoundingScheduleSlotAdjuster(0.25),
                        new FlaggedScheduleSlotAdjuster(flags, "schedule-slot-primary", -3.7))),
                new ArrayList<>(),
                3.2,
                84249.2);
    }
}
