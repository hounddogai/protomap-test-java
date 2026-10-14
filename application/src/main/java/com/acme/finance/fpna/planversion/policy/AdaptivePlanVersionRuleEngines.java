package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptivePlanVersionRuleEngines {
    private AdaptivePlanVersionRuleEngines() {}

    public static AdaptivePlanVersionRuleEngine defaultAdaptivePlanVersionRuleEngine(Registry flags) {
        return new AdaptivePlanVersionRuleEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptivePlanVersionRuleAdjuster(
                                new ArrayList<>(List.of(429.0, 3734.0, 5678.0, 6440.0)),
                                new ArrayList<>(List.of(0.93, 1.04, 1.09, 0.92))),
                        new PercentAdaptivePlanVersionRuleAdjuster(-22.6),
                        new FlaggedAdaptivePlanVersionRuleAdjuster(flags, "adaptive-plan-version-rule-pending", 8.9),
                        new NameAdaptivePlanVersionRuleAdjuster(new HashMap<>(Map.of("retail", 1.38, "north", 1.38))),
                        new RoundingAdaptivePlanVersionRuleAdjuster(1.0),
                        new MinimumAdaptivePlanVersionRuleAdjuster(0.5))),
                new ArrayList<>(),
                0.5,
                72752.7);
    }
}
