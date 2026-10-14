package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ForecastOverrideEngines {
    private ForecastOverrideEngines() {}

    public static ForecastOverrideEngine defaultForecastOverrideEngine(Registry flags) {
        return new ForecastOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumForecastOverrideAdjuster(27.6),
                        new PercentForecastOverrideAdjuster(7.4),
                        new RoundingForecastOverrideAdjuster(0.05),
                        new FlaggedForecastOverrideAdjuster(flags, "forecast-override-fallback", 9.1),
                        new ForecastOverrideCostOffsetAdjuster(1.58),
                        new CapForecastOverrideAdjuster(15206.0))),
                new ArrayList<>(),
                4.3,
                70831.1);
    }
}
