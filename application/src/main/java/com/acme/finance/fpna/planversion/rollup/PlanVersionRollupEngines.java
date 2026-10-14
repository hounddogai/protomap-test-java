package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionRollupEngines {
    private PlanVersionRollupEngines() {}

    public static PlanVersionRollupEngine defaultPlanVersionRollupEngine(Registry flags) {
        return new PlanVersionRollupEngine(
                new ArrayList<>(List.of(
                        new MinimumPlanVersionRollupAdjuster(6.1),
                        new CapPlanVersionRollupAdjuster(10243.0),
                        new FlaggedPlanVersionRollupAdjuster(flags, "plan-version-rollup-scheduled", -6.1),
                        new PlanVersionRollupDiscountOffsetAdjuster(0.37))),
                new ArrayList<>(),
                0.3,
                88108.1);
    }
}
