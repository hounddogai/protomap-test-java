package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SchedulePreferenceEngines {
    private SchedulePreferenceEngines() {}

    public static SchedulePreferenceEngine defaultSchedulePreferenceEngine(Registry flags) {
        return new SchedulePreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentSchedulePreferenceAdjuster(23.5),
                        new RegionSchedulePreferenceAdjuster(new HashMap<>(Map.of("online", 0.87, "retail", 0.82))),
                        new RoundingSchedulePreferenceAdjuster(0.5),
                        new FlaggedSchedulePreferenceAdjuster(flags, "schedule-preference-fallback", -5.8))),
                new ArrayList<>(),
                0.7,
                17349.6);
    }
}
