package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public final class TieredPlanVersionRuleEngines {
    private TieredPlanVersionRuleEngines() {}

    public static TieredPlanVersionRuleEngine defaultTieredPlanVersionRuleEngine() {
        return new TieredPlanVersionRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumTieredPlanVersionRuleAdjuster(36.7),
                        new CapTieredPlanVersionRuleAdjuster(31571.0),
                        new PercentTieredPlanVersionRuleAdjuster(-9.4),
                        new RoundingTieredPlanVersionRuleAdjuster(5.0))),
                new ArrayList<>(),
                3.8,
                55434.8);
    }
}
