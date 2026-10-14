package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleThresholdEngines {
    private ScheduleThresholdEngines() {}

    public static ScheduleThresholdEngine defaultScheduleThresholdEngine() {
        return new ScheduleThresholdEngine(
                new ArrayList<>(List.of(
                        new CapScheduleThresholdAdjuster(47452.0),
                        new TitleScheduleThresholdAdjuster(new HashMap<>(Map.of("north", 1.2, "retail", 0.75))),
                        new RoundingScheduleThresholdAdjuster(0.25))),
                new ArrayList<>(),
                3.5,
                91508.4);
    }
}
