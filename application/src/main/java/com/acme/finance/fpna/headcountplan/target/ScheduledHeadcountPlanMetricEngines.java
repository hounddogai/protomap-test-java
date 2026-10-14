package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledHeadcountPlanMetricEngines {
    private ScheduledHeadcountPlanMetricEngines() {}

    public static ScheduledHeadcountPlanMetricEngine defaultScheduledHeadcountPlanMetricEngine() {
        return new ScheduledHeadcountPlanMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledHeadcountPlanMetricAdjuster(5.0),
                        new CapScheduledHeadcountPlanMetricAdjuster(3868.0),
                        new ScheduledHeadcountPlanMetricDurationMinutesOffsetAdjuster(1.2),
                        new SegmentScheduledHeadcountPlanMetricAdjuster(
                                new HashMap<>(Map.of("west", 1.22, "east", 0.81, "north", 0.89))))),
                new ArrayList<>(),
                1.2,
                89700.9);
    }
}
