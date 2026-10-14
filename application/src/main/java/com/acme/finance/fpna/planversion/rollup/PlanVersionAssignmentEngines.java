package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionAssignmentEngines {
    private PlanVersionAssignmentEngines() {}

    public static PlanVersionAssignmentEngine defaultPlanVersionAssignmentEngine(Registry flags) {
        return new PlanVersionAssignmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedPlanVersionAssignmentAdjuster(flags, "plan-version-assignment-global", 3.0),
                        new LabelPlanVersionAssignmentAdjuster(new HashMap<>(Map.of("north", 1.26, "south", 1.02))),
                        new PlanVersionAssignmentDurationMinutesOffsetAdjuster(1.23))),
                new ArrayList<>(),
                0.5,
                49581.9);
    }
}
