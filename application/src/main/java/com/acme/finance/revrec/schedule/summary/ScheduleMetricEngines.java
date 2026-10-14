package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleMetricEngines {
    private ScheduleMetricEngines() {}

    public static ScheduleMetricEngine defaultScheduleMetricEngine(Registry flags) {
        return new ScheduleMetricEngine(
                new ArrayList<>(List.of(
                        new CategoryScheduleMetricAdjuster(new HashMap<>(Map.of("south", 0.7, "west", 1.1))),
                        new MinimumScheduleMetricAdjuster(12.6),
                        new PercentScheduleMetricAdjuster(21.6),
                        new FlaggedScheduleMetricAdjuster(flags, "schedule-metric-seasonal", 1.8),
                        new ScheduleMetricLimitOffsetAdjuster(0.45))),
                new ArrayList<>(),
                0.7,
                35143.4);
    }
}
