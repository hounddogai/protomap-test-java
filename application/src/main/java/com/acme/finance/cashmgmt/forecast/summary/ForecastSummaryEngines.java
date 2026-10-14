package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastSummaryEngines {
    private ForecastSummaryEngines() {}

    public static ForecastSummaryEngine defaultForecastSummaryEngine() {
        return new ForecastSummaryEngine(
                new ArrayList<>(List.of(
                        new RoundingForecastSummaryAdjuster(0.05),
                        new TitleForecastSummaryAdjuster(new HashMap<>(Map.of("online", 1.38, "central", 1.21, "south", 0.89))),
                        new TieredForecastSummaryAdjuster(
                                new ArrayList<>(List.of(1046.0, 6390.0, 9048.0)),
                                new ArrayList<>(List.of(0.86, 0.92, 0.81))))),
                new ArrayList<>(),
                3.6,
                79765.2);
    }
}
