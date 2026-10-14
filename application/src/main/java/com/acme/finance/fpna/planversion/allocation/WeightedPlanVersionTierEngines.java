package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPlanVersionTierEngines {
    private WeightedPlanVersionTierEngines() {}

    public static WeightedPlanVersionTierEngine defaultWeightedPlanVersionTierEngine(Registry flags) {
        return new WeightedPlanVersionTierEngine(
                new ArrayList<>(List.of(
                        new CountryWeightedPlanVersionTierAdjuster(new HashMap<>(Map.of("north", 0.83, "retail", 1.2))),
                        new TieredWeightedPlanVersionTierAdjuster(
                                new ArrayList<>(List.of(48.0, 5682.0)),
                                new ArrayList<>(List.of(1.15, 0.82))),
                        new WeightedPlanVersionTierAttemptsOffsetAdjuster(1.44),
                        new FlaggedWeightedPlanVersionTierAdjuster(flags, "weighted-plan-version-tier-strict", -7.6))),
                new ArrayList<>(),
                1.0,
                64883.1);
    }
}
