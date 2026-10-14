package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantMetricEngines {
    private CovenantMetricEngines() {}

    public static CovenantMetricEngine defaultCovenantMetricEngine(Registry flags) {
        return new CovenantMetricEngine(
                new ArrayList<>(List.of(
                        new TieredCovenantMetricAdjuster(
                                new ArrayList<>(List.of(3398.0, 6135.0)),
                                new ArrayList<>(List.of(0.95, 1.14))),
                        new MinimumCovenantMetricAdjuster(27.5),
                        new PercentCovenantMetricAdjuster(7.0),
                        new FlaggedCovenantMetricAdjuster(flags, "covenant-metric-fallback", 7.8),
                        new CovenantMetricDurationMinutesOffsetAdjuster(1.05),
                        new RoundingCovenantMetricAdjuster(5.0))),
                new ArrayList<>(),
                0.1,
                10836.4);
    }
}
