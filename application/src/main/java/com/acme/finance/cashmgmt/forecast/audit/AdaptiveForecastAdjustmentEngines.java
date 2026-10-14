package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveForecastAdjustmentEngines {
    private AdaptiveForecastAdjustmentEngines() {}

    public static AdaptiveForecastAdjustmentEngine defaultAdaptiveForecastAdjustmentEngine(Registry flags) {
        return new AdaptiveForecastAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedAdaptiveForecastAdjustmentAdjuster(flags, "adaptive-forecast-adjustment-legacy", 2.6),
                        new RoundingAdaptiveForecastAdjustmentAdjuster(0.5),
                        new TitleAdaptiveForecastAdjustmentAdjuster(new HashMap<>(Map.of("west", 1.03, "online", 0.8))),
                        new AdaptiveForecastAdjustmentUpdatedAtOffsetAdjuster(1.92),
                        new CapAdaptiveForecastAdjustmentAdjuster(23843.0))),
                new ArrayList<>(),
                2.5,
                82080.5);
    }
}
