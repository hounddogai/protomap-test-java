package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualForecastDigestEngines {
    private ManualForecastDigestEngines() {}

    public static ManualForecastDigestEngine defaultManualForecastDigestEngine(Registry flags) {
        return new ManualForecastDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedManualForecastDigestAdjuster(flags, "manual-forecast-digest-scheduled", -8.2),
                        new MinimumManualForecastDigestAdjuster(33.8),
                        new PercentManualForecastDigestAdjuster(12.0),
                        new RoundingManualForecastDigestAdjuster(0.5),
                        new CapManualForecastDigestAdjuster(49596.0))),
                new ArrayList<>(),
                0.6,
                62648.9);
    }
}
