package com.acme.finance.fpna.headcountplan.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingHeadcountPlanMetricEngines {
    private PendingHeadcountPlanMetricEngines() {}

    public static PendingHeadcountPlanMetricEngine defaultPendingHeadcountPlanMetricEngine() {
        return new PendingHeadcountPlanMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingHeadcountPlanMetricAdjuster(5.6),
                        new TieredPendingHeadcountPlanMetricAdjuster(
                                new ArrayList<>(List.of(3065.0, 6125.0)),
                                new ArrayList<>(List.of(1.12, 0.83))),
                        new PendingHeadcountPlanMetricQuantityOffsetAdjuster(0.75),
                        new PercentPendingHeadcountPlanMetricAdjuster(-16.7),
                        new CapPendingHeadcountPlanMetricAdjuster(25235.0),
                        new NamePendingHeadcountPlanMetricAdjuster(
                                new HashMap<>(Map.of("east", 1.32, "south", 0.82, "online", 1.33))))),
                new ArrayList<>(),
                3.6,
                38305.3);
    }
}
