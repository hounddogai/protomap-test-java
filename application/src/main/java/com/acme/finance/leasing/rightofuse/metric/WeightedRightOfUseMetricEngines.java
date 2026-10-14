package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedRightOfUseMetricEngines {
    private WeightedRightOfUseMetricEngines() {}

    public static WeightedRightOfUseMetricEngine defaultWeightedRightOfUseMetricEngine() {
        return new WeightedRightOfUseMetricEngine(
                new ArrayList<>(List.of(
                        new SegmentWeightedRightOfUseMetricAdjuster(new HashMap<>(Map.of("west", 0.9, "retail", 0.91))),
                        new RoundingWeightedRightOfUseMetricAdjuster(1.0),
                        new CapWeightedRightOfUseMetricAdjuster(19259.0))),
                new ArrayList<>(),
                2.9,
                73449.3);
    }
}
