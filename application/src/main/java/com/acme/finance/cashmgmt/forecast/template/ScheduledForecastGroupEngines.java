package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledForecastGroupEngines {
    private ScheduledForecastGroupEngines() {}

    public static ScheduledForecastGroupEngine defaultScheduledForecastGroupEngine() {
        return new ScheduledForecastGroupEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledForecastGroupAdjuster(34.3),
                        new LocaleScheduledForecastGroupAdjuster(
                                new HashMap<>(Map.of("central", 1.37, "retail", 1.14, "west", 0.89))),
                        new CapScheduledForecastGroupAdjuster(44507.0),
                        new TieredScheduledForecastGroupAdjuster(
                                new ArrayList<>(List.of(1319.0, 4070.0)),
                                new ArrayList<>(List.of(1.09, 0.82))),
                        new ScheduledForecastGroupBudgetOffsetAdjuster(0.45))),
                new ArrayList<>(),
                1.9,
                18979.2);
    }
}
