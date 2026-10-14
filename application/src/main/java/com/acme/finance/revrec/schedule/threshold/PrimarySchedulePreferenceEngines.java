package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySchedulePreferenceEngines {
    private PrimarySchedulePreferenceEngines() {}

    public static PrimarySchedulePreferenceEngine defaultPrimarySchedulePreferenceEngine(Registry flags) {
        return new PrimarySchedulePreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumPrimarySchedulePreferenceAdjuster(39.2),
                        new PercentPrimarySchedulePreferenceAdjuster(-16.3),
                        new PrimarySchedulePreferenceAmountOffsetAdjuster(0.85),
                        new CountryPrimarySchedulePreferenceAdjuster(new HashMap<>(Map.of("online", 0.72, "east", 1.33))),
                        new FlaggedPrimarySchedulePreferenceAdjuster(flags, "primary-schedule-preference-capped", 6.8),
                        new TieredPrimarySchedulePreferenceAdjuster(
                                new ArrayList<>(List.of(4066.0, 4608.0, 9953.0)),
                                new ArrayList<>(List.of(1.0, 0.9, 1.15))))),
                new ArrayList<>(),
                0.8,
                79485.7);
    }
}
