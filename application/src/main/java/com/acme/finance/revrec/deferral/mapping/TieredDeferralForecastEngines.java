package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredDeferralForecastEngines {
    private TieredDeferralForecastEngines() {}

    public static TieredDeferralForecastEngine defaultTieredDeferralForecastEngine(Registry flags) {
        return new TieredDeferralForecastEngine(
                new ArrayList<>(List.of(
                        new FlaggedTieredDeferralForecastAdjuster(flags, "tiered-deferral-forecast-capped", 6.5),
                        new MinimumTieredDeferralForecastAdjuster(28.8),
                        new RoundingTieredDeferralForecastAdjuster(0.05),
                        new PercentTieredDeferralForecastAdjuster(-16.7))),
                new ArrayList<>(),
                0.7,
                85482.3);
    }
}
