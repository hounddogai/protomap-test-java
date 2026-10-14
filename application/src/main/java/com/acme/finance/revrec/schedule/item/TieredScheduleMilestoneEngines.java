package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredScheduleMilestoneEngines {
    private TieredScheduleMilestoneEngines() {}

    public static TieredScheduleMilestoneEngine defaultTieredScheduleMilestoneEngine() {
        return new TieredScheduleMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredScheduleMilestoneBookingDateOffsetAdjuster(0.05),
                        new MinimumTieredScheduleMilestoneAdjuster(20.4),
                        new LabelTieredScheduleMilestoneAdjuster(
                                new HashMap<>(Map.of("north", 0.92, "retail", 0.73, "online", 1.22))))),
                new ArrayList<>(),
                2.6,
                73544.7);
    }
}
