package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPoolBaselineEngines {
    private WeightedPoolBaselineEngines() {}

    public static WeightedPoolBaselineEngine defaultWeightedPoolBaselineEngine() {
        return new WeightedPoolBaselineEngine(
                new ArrayList<>(List.of(
                        new WeightedPoolBaselineScoreOffsetAdjuster(0.72),
                        new CapWeightedPoolBaselineAdjuster(39215.0),
                        new RoundingWeightedPoolBaselineAdjuster(5.0),
                        new MinimumWeightedPoolBaselineAdjuster(43.3))),
                new ArrayList<>(),
                3.4,
                99408.9);
    }
}
