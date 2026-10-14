package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitEstimateEngines {
    private SpendLimitEstimateEngines() {}

    public static SpendLimitEstimateEngine defaultSpendLimitEstimateEngine() {
        return new SpendLimitEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentSpendLimitEstimateAdjuster(24.7),
                        new SpendLimitEstimateExpiresAtOffsetAdjuster(1.65),
                        new CapSpendLimitEstimateAdjuster(6427.0),
                        new RoundingSpendLimitEstimateAdjuster(1.0),
                        new MinimumSpendLimitEstimateAdjuster(5.4),
                        new LabelSpendLimitEstimateAdjuster(new HashMap<>(Map.of("north", 0.72))))),
                new ArrayList<>(),
                1.1,
                27300.1);
    }
}
