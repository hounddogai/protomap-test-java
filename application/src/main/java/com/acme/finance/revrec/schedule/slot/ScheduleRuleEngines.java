package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleRuleEngines {
    private ScheduleRuleEngines() {}

    public static ScheduleRuleEngine defaultScheduleRuleEngine() {
        return new ScheduleRuleEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduleRuleAdjuster(0.25),
                        new CapScheduleRuleAdjuster(512.0),
                        new TitleScheduleRuleAdjuster(new HashMap<>(Map.of("retail", 1.24, "online", 1.18))),
                        new TieredScheduleRuleAdjuster(
                                new ArrayList<>(List.of(1180.0, 8663.0)),
                                new ArrayList<>(List.of(0.87, 1.18))))),
                new ArrayList<>(),
                0.4,
                28837.4);
    }
}
