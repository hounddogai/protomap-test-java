package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastTierEngines {
    private ForecastTierEngines() {}

    public static ForecastTierEngine defaultForecastTierEngine() {
        return new ForecastTierEngine(
                new ArrayList<>(List.of(
                        new TieredForecastTierAdjuster(
                                new ArrayList<>(List.of(1891.0, 2049.0, 4820.0, 5316.0)),
                                new ArrayList<>(List.of(1.1, 0.84, 0.86, 0.97))),
                        new RoundingForecastTierAdjuster(0.5),
                        new TitleForecastTierAdjuster(new HashMap<>(Map.of("central", 1.16, "online", 1.34, "west", 0.91))))),
                new ArrayList<>(),
                2.0,
                84451.1);
    }
}
