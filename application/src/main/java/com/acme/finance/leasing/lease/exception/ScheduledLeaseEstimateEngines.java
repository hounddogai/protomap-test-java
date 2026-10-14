package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledLeaseEstimateEngines {
    private ScheduledLeaseEstimateEngines() {}

    public static ScheduledLeaseEstimateEngine defaultScheduledLeaseEstimateEngine() {
        return new ScheduledLeaseEstimateEngine(
                new ArrayList<>(List.of(
                        new CapScheduledLeaseEstimateAdjuster(25313.0),
                        new RoundingScheduledLeaseEstimateAdjuster(1.0),
                        new MinimumScheduledLeaseEstimateAdjuster(12.8),
                        new UnitScheduledLeaseEstimateAdjuster(
                                new HashMap<>(Map.of("online", 0.9, "south", 1.19, "retail", 0.76))))),
                new ArrayList<>(),
                1.6,
                81220.3);
    }
}
