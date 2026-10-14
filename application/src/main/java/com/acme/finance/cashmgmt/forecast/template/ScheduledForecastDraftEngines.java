package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledForecastDraftEngines {
    private ScheduledForecastDraftEngines() {}

    public static ScheduledForecastDraftEngine defaultScheduledForecastDraftEngine() {
        return new ScheduledForecastDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledForecastDraftAdjuster(5.0),
                        new ScheduledForecastDraftCapacityOffsetAdjuster(1.79),
                        new CapScheduledForecastDraftAdjuster(19876.0),
                        new TieredScheduledForecastDraftAdjuster(
                                new ArrayList<>(List.of(770.0, 5849.0)),
                                new ArrayList<>(List.of(1.06, 0.97))))),
                new ArrayList<>(),
                0.8,
                55590.0);
    }
}
