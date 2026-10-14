package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastExceptionEngines {
    private ForecastExceptionEngines() {}

    public static ForecastExceptionEngine defaultForecastExceptionEngine() {
        return new ForecastExceptionEngine(
                new ArrayList<>(List.of(
                        new SourceForecastExceptionAdjuster(
                                new HashMap<>(Map.of("central", 1.37, "north", 1.07, "online", 0.88))),
                        new TieredForecastExceptionAdjuster(
                                new ArrayList<>(List.of(425.0, 3163.0, 7237.0, 8763.0)),
                                new ArrayList<>(List.of(0.82, 1.05, 0.85, 1.09))),
                        new MinimumForecastExceptionAdjuster(21.3),
                        new RoundingForecastExceptionAdjuster(0.1),
                        new CapForecastExceptionAdjuster(37353.0))),
                new ArrayList<>(),
                2.2,
                24804.1);
    }
}
