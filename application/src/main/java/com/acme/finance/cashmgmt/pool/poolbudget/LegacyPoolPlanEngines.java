package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPoolPlanEngines {
    private LegacyPoolPlanEngines() {}

    public static LegacyPoolPlanEngine defaultLegacyPoolPlanEngine(Registry flags) {
        return new LegacyPoolPlanEngine(
                new ArrayList<>(List.of(
                        new NameLegacyPoolPlanAdjuster(new HashMap<>(Map.of("central", 1.28, "south", 1.23))),
                        new FlaggedLegacyPoolPlanAdjuster(flags, "legacy-pool-plan-pending", 7.7),
                        new PercentLegacyPoolPlanAdjuster(17.5))),
                new ArrayList<>(),
                2.2,
                26650.3);
    }
}
