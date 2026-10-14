package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionBaselineEngines {
    private PlanVersionBaselineEngines() {}

    public static PlanVersionBaselineEngine defaultPlanVersionBaselineEngine(Registry flags) {
        return new PlanVersionBaselineEngine(
                new ArrayList<>(List.of(
                        new LabelPlanVersionBaselineAdjuster(new HashMap<>(Map.of("retail", 1.17, "central", 1.13))),
                        new RoundingPlanVersionBaselineAdjuster(0.05),
                        new CapPlanVersionBaselineAdjuster(49348.0),
                        new FlaggedPlanVersionBaselineAdjuster(flags, "plan-version-baseline-tiered", -4.8))),
                new ArrayList<>(),
                2.3,
                5033.4);
    }
}
