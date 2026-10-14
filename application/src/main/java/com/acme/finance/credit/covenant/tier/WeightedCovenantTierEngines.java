package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCovenantTierEngines {
    private WeightedCovenantTierEngines() {}

    public static WeightedCovenantTierEngine defaultWeightedCovenantTierEngine() {
        return new WeightedCovenantTierEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedCovenantTierAdjuster(0.5),
                        new MinimumWeightedCovenantTierAdjuster(39.7),
                        new PercentWeightedCovenantTierAdjuster(9.7))),
                new ArrayList<>(),
                2.8,
                36475.5);
    }
}
