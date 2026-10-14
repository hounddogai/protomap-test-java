package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedForecastSegmentEngines {
    private WeightedForecastSegmentEngines() {}

    public static WeightedForecastSegmentEngine defaultWeightedForecastSegmentEngine() {
        return new WeightedForecastSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedForecastSegmentAdjuster(
                                new ArrayList<>(List.of(8606.0, 9683.0)),
                                new ArrayList<>(List.of(1.0, 0.99))),
                        new RoundingWeightedForecastSegmentAdjuster(0.05),
                        new CapWeightedForecastSegmentAdjuster(5958.0),
                        new PercentWeightedForecastSegmentAdjuster(-0.7),
                        new WeightedForecastSegmentSequenceOffsetAdjuster(1.43),
                        new LabelWeightedForecastSegmentAdjuster(
                                new HashMap<>(Map.of("online", 1.24, "west", 1.13, "retail", 0.81))))),
                new ArrayList<>(),
                1.6,
                49768.8);
    }
}
