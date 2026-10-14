package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCashPositionSegmentEngines {
    private WeightedCashPositionSegmentEngines() {}

    public static WeightedCashPositionSegmentEngine defaultWeightedCashPositionSegmentEngine() {
        return new WeightedCashPositionSegmentEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedCashPositionSegmentAdjuster(5.0),
                        new NameWeightedCashPositionSegmentAdjuster(new HashMap<>(Map.of("west", 1.39))),
                        new TieredWeightedCashPositionSegmentAdjuster(
                                new ArrayList<>(List.of(2238.0, 5358.0)),
                                new ArrayList<>(List.of(1.03, 0.96))),
                        new PercentWeightedCashPositionSegmentAdjuster(-5.8),
                        new CapWeightedCashPositionSegmentAdjuster(37852.0))),
                new ArrayList<>(),
                0.9,
                54924.2);
    }
}
