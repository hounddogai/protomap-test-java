package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingForecastSlotEngines {
    private PendingForecastSlotEngines() {}

    public static PendingForecastSlotEngine defaultPendingForecastSlotEngine(Registry flags) {
        return new PendingForecastSlotEngine(
                new ArrayList<>(List.of(
                        new PercentPendingForecastSlotAdjuster(6.1),
                        new PendingForecastSlotGraceDaysOffsetAdjuster(1.93),
                        new FlaggedPendingForecastSlotAdjuster(flags, "pending-forecast-slot-primary", -5.2),
                        new RoundingPendingForecastSlotAdjuster(0.1))),
                new ArrayList<>(),
                1.6,
                87352.9);
    }
}
