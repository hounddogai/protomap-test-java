package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public final class StrictForecastDraftEngines {
    private StrictForecastDraftEngines() {}

    public static StrictForecastDraftEngine defaultStrictForecastDraftEngine() {
        return new StrictForecastDraftEngine(
                new ArrayList<>(List.of(
                        new TieredStrictForecastDraftAdjuster(
                                new ArrayList<>(List.of(649.0, 1558.0, 5073.0)),
                                new ArrayList<>(List.of(0.9, 1.01, 1.05))),
                        new StrictForecastDraftMinimumOffsetAdjuster(1.64),
                        new RoundingStrictForecastDraftAdjuster(0.5),
                        new PercentStrictForecastDraftAdjuster(10.7),
                        new CapStrictForecastDraftAdjuster(30587.0),
                        new MinimumStrictForecastDraftAdjuster(3.5))),
                new ArrayList<>(),
                0.6,
                48640.0);
    }
}
