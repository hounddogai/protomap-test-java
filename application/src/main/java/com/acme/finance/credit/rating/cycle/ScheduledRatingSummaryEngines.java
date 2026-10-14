package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRatingSummaryEngines {
    private ScheduledRatingSummaryEngines() {}

    public static ScheduledRatingSummaryEngine defaultScheduledRatingSummaryEngine() {
        return new ScheduledRatingSummaryEngine(
                new ArrayList<>(List.of(
                        new CapScheduledRatingSummaryAdjuster(15194.0),
                        new RoundingScheduledRatingSummaryAdjuster(0.05),
                        new MinimumScheduledRatingSummaryAdjuster(32.8),
                        new CategoryScheduledRatingSummaryAdjuster(
                                new HashMap<>(Map.of("retail", 1.0, "central", 1.19, "west", 1.38))),
                        new ScheduledRatingSummaryMinimumOffsetAdjuster(0.19),
                        new TieredScheduledRatingSummaryAdjuster(
                                new ArrayList<>(List.of(4390.0, 5071.0, 6158.0)),
                                new ArrayList<>(List.of(1.1, 1.05, 1.14))))),
                new ArrayList<>(),
                3.8,
                16537.6);
    }
}
