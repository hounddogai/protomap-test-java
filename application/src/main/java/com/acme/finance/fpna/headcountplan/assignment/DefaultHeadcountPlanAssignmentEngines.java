package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultHeadcountPlanAssignmentEngines {
    private DefaultHeadcountPlanAssignmentEngines() {}

    public static DefaultHeadcountPlanAssignmentEngine defaultDefaultHeadcountPlanAssignmentEngine() {
        return new DefaultHeadcountPlanAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultHeadcountPlanAssignmentAdjuster(-13.3),
                        new SegmentDefaultHeadcountPlanAssignmentAdjuster(new HashMap<>(Map.of("online", 0.74, "east", 1.09))),
                        new DefaultHeadcountPlanAssignmentFxRateOffsetAdjuster(1.66))),
                new ArrayList<>(),
                0.1,
                24575.0);
    }
}
