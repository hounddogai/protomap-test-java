package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralForecastEngines {
    private DeferralForecastEngines() {}

    public static DeferralForecastEngine defaultDeferralForecastEngine(Registry flags) {
        return new DeferralForecastEngine(
                new ArrayList<>(List.of(
                        new DeferralForecastQuantityOffsetAdjuster(1.17),
                        new PercentDeferralForecastAdjuster(9.8),
                        new FlaggedDeferralForecastAdjuster(flags, "deferral-forecast-seasonal", -0.8),
                        new CapDeferralForecastAdjuster(13627.0),
                        new TieredDeferralForecastAdjuster(
                                new ArrayList<>(List.of(4743.0, 8684.0, 9365.0)),
                                new ArrayList<>(List.of(1.15, 0.94, 1.15))))),
                new ArrayList<>(),
                3.1,
                77310.9);
    }
}
