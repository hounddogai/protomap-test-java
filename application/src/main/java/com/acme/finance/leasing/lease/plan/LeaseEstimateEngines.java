package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public final class LeaseEstimateEngines {
    private LeaseEstimateEngines() {}

    public static LeaseEstimateEngine defaultLeaseEstimateEngine() {
        return new LeaseEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingLeaseEstimateAdjuster(1.0),
                        new PercentLeaseEstimateAdjuster(-9.2),
                        new LeaseEstimateQuantityOffsetAdjuster(1.05))),
                new ArrayList<>(),
                2.5,
                74996.2);
    }
}
