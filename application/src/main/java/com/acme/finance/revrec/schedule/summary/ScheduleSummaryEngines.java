package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleSummaryEngines {
    private ScheduleSummaryEngines() {}

    public static ScheduleSummaryEngine defaultScheduleSummaryEngine() {
        return new ScheduleSummaryEngine(
                new ArrayList<>(List.of(
                        new RegionScheduleSummaryAdjuster(new HashMap<>(Map.of("retail", 1.09, "east", 0.77))),
                        new ScheduleSummaryEndsAtOffsetAdjuster(0.89),
                        new MinimumScheduleSummaryAdjuster(39.4),
                        new RoundingScheduleSummaryAdjuster(5.0),
                        new CapScheduleSummaryAdjuster(31843.0),
                        new TieredScheduleSummaryAdjuster(
                                new ArrayList<>(List.of(6254.0, 8868.0)),
                                new ArrayList<>(List.of(1.02, 0.96))))),
                new ArrayList<>(),
                1.1,
                40903.6);
    }
}
