package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ForecastDigestEngines {
    private ForecastDigestEngines() {}

    public static ForecastDigestEngine defaultForecastDigestEngine() {
        return new ForecastDigestEngine(
                new ArrayList<>(List.of(
                        new CapForecastDigestAdjuster(18710.0),
                        new RoundingForecastDigestAdjuster(0.25),
                        new ForecastDigestRateOffsetAdjuster(1.79),
                        new TieredForecastDigestAdjuster(
                                new ArrayList<>(List.of(782.0, 4670.0)),
                                new ArrayList<>(List.of(1.07, 0.8))))),
                new ArrayList<>(),
                5.0,
                67159.1);
    }
}
