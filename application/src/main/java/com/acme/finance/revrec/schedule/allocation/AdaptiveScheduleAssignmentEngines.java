package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveScheduleAssignmentEngines {
    private AdaptiveScheduleAssignmentEngines() {}

    public static AdaptiveScheduleAssignmentEngine defaultAdaptiveScheduleAssignmentEngine() {
        return new AdaptiveScheduleAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveScheduleAssignmentAdjuster(0.05),
                        new CapAdaptiveScheduleAssignmentAdjuster(19165.0),
                        new TitleAdaptiveScheduleAssignmentAdjuster(new HashMap<>(Map.of("central", 1.31, "north", 1.08))),
                        new TieredAdaptiveScheduleAssignmentAdjuster(
                                new ArrayList<>(List.of(192.0, 3450.0, 4695.0, 7978.0)),
                                new ArrayList<>(List.of(0.84, 1.17, 0.91, 0.81))),
                        new AdaptiveScheduleAssignmentScoreOffsetAdjuster(0.67))),
                new ArrayList<>(),
                4.4,
                73857.6);
    }
}
