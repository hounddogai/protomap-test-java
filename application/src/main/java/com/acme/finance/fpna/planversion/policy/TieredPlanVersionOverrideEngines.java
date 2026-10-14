package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPlanVersionOverrideEngines {
    private TieredPlanVersionOverrideEngines() {}

    public static TieredPlanVersionOverrideEngine defaultTieredPlanVersionOverrideEngine(Registry flags) {
        return new TieredPlanVersionOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredTieredPlanVersionOverrideAdjuster(
                                new ArrayList<>(List.of(3594.0, 7979.0, 8074.0)),
                                new ArrayList<>(List.of(0.83, 1.02, 1.01))),
                        new PercentTieredPlanVersionOverrideAdjuster(-19.8),
                        new LocaleTieredPlanVersionOverrideAdjuster(new HashMap<>(Map.of("online", 1.16, "south", 0.83))),
                        new FlaggedTieredPlanVersionOverrideAdjuster(flags, "tiered-plan-version-override-regional", 2.2))),
                new ArrayList<>(),
                4.4,
                43963.4);
    }
}
