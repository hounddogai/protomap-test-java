package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ForecastPlanEngines {
    private ForecastPlanEngines() {}

    public static ForecastPlanEngine defaultForecastPlanEngine(Registry flags) {
        return new ForecastPlanEngine(
                new ArrayList<>(List.of(
                        new MinimumForecastPlanAdjuster(41.4),
                        new RoundingForecastPlanAdjuster(0.25),
                        new TieredForecastPlanAdjuster(
                                new ArrayList<>(List.of(600.0, 3948.0, 7637.0, 7976.0)),
                                new ArrayList<>(List.of(1.2, 0.88, 0.91, 1.18))),
                        new FlaggedForecastPlanAdjuster(flags, "forecast-plan-primary", -9.1),
                        new PercentForecastPlanAdjuster(-16.7),
                        new CapForecastPlanAdjuster(34696.0))),
                new ArrayList<>(),
                2.2,
                60909.2);
    }
}
