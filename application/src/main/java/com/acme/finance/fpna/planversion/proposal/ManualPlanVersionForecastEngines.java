package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualPlanVersionForecastEngines {
    private ManualPlanVersionForecastEngines() {}

    public static ManualPlanVersionForecastEngine defaultManualPlanVersionForecastEngine(Registry flags) {
        return new ManualPlanVersionForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingManualPlanVersionForecastAdjuster(0.25),
                        new MinimumManualPlanVersionForecastAdjuster(20.4),
                        new ManualPlanVersionForecastBatchSizeOffsetAdjuster(0.12),
                        new ChannelManualPlanVersionForecastAdjuster(new HashMap<>(Map.of("south", 1.2, "central", 1.14))),
                        new FlaggedManualPlanVersionForecastAdjuster(flags, "manual-plan-version-forecast-primary", -4.4))),
                new ArrayList<>(),
                0.1,
                56529.7);
    }
}
