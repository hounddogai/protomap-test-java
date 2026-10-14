package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingCashPositionForecastEngines {
    private RollingCashPositionForecastEngines() {}

    public static RollingCashPositionForecastEngine defaultRollingCashPositionForecastEngine(Registry flags) {
        return new RollingCashPositionForecastEngine(
                new ArrayList<>(List.of(
                        new TieredRollingCashPositionForecastAdjuster(
                                new ArrayList<>(List.of(3285.0, 9167.0)),
                                new ArrayList<>(List.of(1.16, 1.07))),
                        new PercentRollingCashPositionForecastAdjuster(-9.6),
                        new RoundingRollingCashPositionForecastAdjuster(0.5),
                        new FlaggedRollingCashPositionForecastAdjuster(flags, "rolling-cash-position-forecast-weighted", -9.9),
                        new CapRollingCashPositionForecastAdjuster(27877.0))),
                new ArrayList<>(),
                0.1,
                34182.8);
    }
}
