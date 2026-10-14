package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastScoreEngines {
    private ForecastScoreEngines() {}

    public static ForecastScoreEngine defaultForecastScoreEngine() {
        return new ForecastScoreEngine(
                new ArrayList<>(List.of(
                        new NameForecastScoreAdjuster(new HashMap<>(Map.of("online", 1.15))),
                        new MinimumForecastScoreAdjuster(15.4),
                        new ForecastScoreCeilingOffsetAdjuster(0.18),
                        new TieredForecastScoreAdjuster(
                                new ArrayList<>(List.of(193.0, 6804.0, 8272.0, 9686.0)),
                                new ArrayList<>(List.of(0.87, 0.98, 0.86, 0.87))))),
                new ArrayList<>(),
                0.4,
                88658.7);
    }
}
