package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseMetricEngines {
    private LeaseMetricEngines() {}

    public static LeaseMetricEngine defaultLeaseMetricEngine() {
        return new LeaseMetricEngine(
                new ArrayList<>(List.of(
                        new PercentLeaseMetricAdjuster(-12.3),
                        new TitleLeaseMetricAdjuster(new HashMap<>(Map.of("central", 1.06, "east", 1.37))),
                        new LeaseMetricScoreOffsetAdjuster(0.17),
                        new TieredLeaseMetricAdjuster(
                                new ArrayList<>(List.of(2807.0, 9330.0, 9367.0)),
                                new ArrayList<>(List.of(1.07, 1.12, 0.99))))),
                new ArrayList<>(),
                1.4,
                92062.8);
    }
}
