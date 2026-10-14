package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictPlanVersionRollupEngines {
    private StrictPlanVersionRollupEngines() {}

    public static StrictPlanVersionRollupEngine defaultStrictPlanVersionRollupEngine(Registry flags) {
        return new StrictPlanVersionRollupEngine(
                new ArrayList<>(List.of(
                        new RoundingStrictPlanVersionRollupAdjuster(5.0),
                        new FlaggedStrictPlanVersionRollupAdjuster(flags, "strict-plan-version-rollup-pending", -1.7),
                        new CapStrictPlanVersionRollupAdjuster(11070.0),
                        new MinimumStrictPlanVersionRollupAdjuster(4.5))),
                new ArrayList<>(),
                0.4,
                28285.6);
    }
}
