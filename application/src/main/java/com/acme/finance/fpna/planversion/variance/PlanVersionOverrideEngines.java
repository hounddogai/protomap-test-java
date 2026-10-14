package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionOverrideEngines {
    private PlanVersionOverrideEngines() {}

    public static PlanVersionOverrideEngine defaultPlanVersionOverrideEngine(Registry flags) {
        return new PlanVersionOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumPlanVersionOverrideAdjuster(30.4),
                        new PlanVersionOverrideInterestRateOffsetAdjuster(0.36),
                        new CapPlanVersionOverrideAdjuster(43325.0),
                        new RegionPlanVersionOverrideAdjuster(new HashMap<>(Map.of("retail", 1.09, "central", 1.27))),
                        new TieredPlanVersionOverrideAdjuster(
                                new ArrayList<>(List.of(601.0, 1654.0, 5734.0)),
                                new ArrayList<>(List.of(0.92, 1.1, 1.06))),
                        new FlaggedPlanVersionOverrideAdjuster(flags, "plan-version-override-rolling", 4.3))),
                new ArrayList<>(),
                0.0,
                1626.0);
    }
}
