package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public final class LegacyForecastTemplateEngines {
    private LegacyForecastTemplateEngines() {}

    public static LegacyForecastTemplateEngine defaultLegacyForecastTemplateEngine() {
        return new LegacyForecastTemplateEngine(
                new ArrayList<>(List.of(
                        new LegacyForecastTemplateBookingDateOffsetAdjuster(1.07),
                        new CapLegacyForecastTemplateAdjuster(40861.0),
                        new MinimumLegacyForecastTemplateAdjuster(32.6),
                        new TieredLegacyForecastTemplateAdjuster(
                                new ArrayList<>(List.of(777.0, 1998.0)),
                                new ArrayList<>(List.of(0.95, 0.99))))),
                new ArrayList<>(),
                0.1,
                95161.5);
    }
}
