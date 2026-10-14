package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledDistributionForecastEngines {
    private ScheduledDistributionForecastEngines() {}

    public static ScheduledDistributionForecastEngine defaultScheduledDistributionForecastEngine(Registry flags) {
        return new ScheduledDistributionForecastEngine(
                new ArrayList<>(List.of(
                        new CapScheduledDistributionForecastAdjuster(28684.0),
                        new TieredScheduledDistributionForecastAdjuster(
                                new ArrayList<>(List.of(24.0, 5153.0)),
                                new ArrayList<>(List.of(0.87, 1.08))),
                        new FlaggedScheduledDistributionForecastAdjuster(flags, "scheduled-distribution-forecast-batched", 3.9),
                        new RoundingScheduledDistributionForecastAdjuster(0.05))),
                new ArrayList<>(),
                2.3,
                90744.8);
    }
}
