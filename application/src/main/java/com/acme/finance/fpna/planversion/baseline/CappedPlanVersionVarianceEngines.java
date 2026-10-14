package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedPlanVersionVarianceEngines {
    private CappedPlanVersionVarianceEngines() {}

    public static CappedPlanVersionVarianceEngine defaultCappedPlanVersionVarianceEngine(Registry flags) {
        return new CappedPlanVersionVarianceEngine(
                new ArrayList<>(List.of(
                        new MinimumCappedPlanVersionVarianceAdjuster(47.4),
                        new CapCappedPlanVersionVarianceAdjuster(16434.0),
                        new RegionCappedPlanVersionVarianceAdjuster(
                                new HashMap<>(Map.of("east", 1.26, "north", 0.93, "west", 1.37))),
                        new RoundingCappedPlanVersionVarianceAdjuster(0.1),
                        new FlaggedCappedPlanVersionVarianceAdjuster(flags, "capped-plan-version-variance-capped", 4.2),
                        new TieredCappedPlanVersionVarianceAdjuster(
                                new ArrayList<>(List.of(3463.0, 5559.0, 6715.0, 8758.0)),
                                new ArrayList<>(List.of(1.05, 0.97, 1.05, 0.8))))),
                new ArrayList<>(),
                1.9,
                14038.1);
    }
}
