package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRightOfUseAssignmentEngines {
    private ScheduledRightOfUseAssignmentEngines() {}

    public static ScheduledRightOfUseAssignmentEngine defaultScheduledRightOfUseAssignmentEngine() {
        return new ScheduledRightOfUseAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledRightOfUseAssignmentAdjuster(0.25),
                        new CapScheduledRightOfUseAssignmentAdjuster(47504.0),
                        new PercentScheduledRightOfUseAssignmentAdjuster(-8.4),
                        new TitleScheduledRightOfUseAssignmentAdjuster(
                                new HashMap<>(Map.of("online", 0.72, "west", 1.31, "east", 0.96))))),
                new ArrayList<>(),
                0.6,
                40102.6);
    }
}
