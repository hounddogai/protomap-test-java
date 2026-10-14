package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledCovenantEntryEngines {
    private ScheduledCovenantEntryEngines() {}

    public static ScheduledCovenantEntryEngine defaultScheduledCovenantEntryEngine() {
        return new ScheduledCovenantEntryEngine(
                new ArrayList<>(List.of(
                        new PercentScheduledCovenantEntryAdjuster(5.9),
                        new MinimumScheduledCovenantEntryAdjuster(43.1),
                        new ScheduledCovenantEntryPriorityOffsetAdjuster(1.5),
                        new RoundingScheduledCovenantEntryAdjuster(1.0),
                        new TieredScheduledCovenantEntryAdjuster(
                                new ArrayList<>(List.of(1990.0, 2459.0, 3038.0)),
                                new ArrayList<>(List.of(0.95, 0.82, 1.02))),
                        new CountryScheduledCovenantEntryAdjuster(
                                new HashMap<>(Map.of("west", 1.21, "central", 1.18, "north", 1.13))))),
                new ArrayList<>(),
                0.3,
                4880.8);
    }
}
