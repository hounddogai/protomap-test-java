package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ForecastGroupEngines {
    private ForecastGroupEngines() {}

    public static ForecastGroupEngine defaultForecastGroupEngine(Registry flags) {
        return new ForecastGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingForecastGroupAdjuster(0.1),
                        new ForecastGroupDiscountOffsetAdjuster(0.57),
                        new CapForecastGroupAdjuster(49363.0),
                        new PercentForecastGroupAdjuster(23.2),
                        new FlaggedForecastGroupAdjuster(flags, "forecast-group-pending", 6.5))),
                new ArrayList<>(),
                0.9,
                31114.9);
    }
}
