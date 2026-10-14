package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualRenewalForecastEngines {
    private ManualRenewalForecastEngines() {}

    public static ManualRenewalForecastEngine defaultManualRenewalForecastEngine(Registry flags) {
        return new ManualRenewalForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingManualRenewalForecastAdjuster(0.05),
                        new PercentManualRenewalForecastAdjuster(14.1),
                        new FlaggedManualRenewalForecastAdjuster(flags, "manual-renewal-forecast-regional", 7.3),
                        new ManualRenewalForecastPriorityOffsetAdjuster(1.13),
                        new TieredManualRenewalForecastAdjuster(
                                new ArrayList<>(List.of(1707.0, 2098.0, 2301.0)),
                                new ArrayList<>(List.of(1.14, 1.03, 0.99))))),
                new ArrayList<>(),
                1.7,
                65954.2);
    }
}
