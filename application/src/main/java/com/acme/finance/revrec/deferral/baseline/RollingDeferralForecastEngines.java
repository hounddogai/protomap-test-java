package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public final class RollingDeferralForecastEngines {
    private RollingDeferralForecastEngines() {}

    public static RollingDeferralForecastEngine defaultRollingDeferralForecastEngine() {
        return new RollingDeferralForecastEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingDeferralForecastAdjuster(48.3),
                        new RollingDeferralForecastWindowDaysOffsetAdjuster(0.12),
                        new TieredRollingDeferralForecastAdjuster(
                                new ArrayList<>(List.of(1919.0, 8310.0)),
                                new ArrayList<>(List.of(0.97, 0.85))),
                        new RoundingRollingDeferralForecastAdjuster(0.5))),
                new ArrayList<>(),
                4.9,
                71010.3);
    }
}
