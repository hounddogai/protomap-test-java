package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public final class WeightedNavThresholdEngines {
    private WeightedNavThresholdEngines() {}

    public static WeightedNavThresholdEngine defaultWeightedNavThresholdEngine() {
        return new WeightedNavThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentWeightedNavThresholdAdjuster(-8.5),
                        new MinimumWeightedNavThresholdAdjuster(14.5),
                        new CapWeightedNavThresholdAdjuster(32064.0),
                        new RoundingWeightedNavThresholdAdjuster(0.1),
                        new WeightedNavThresholdLimitOffsetAdjuster(0.1))),
                new ArrayList<>(),
                1.3,
                20047.1);
    }
}
