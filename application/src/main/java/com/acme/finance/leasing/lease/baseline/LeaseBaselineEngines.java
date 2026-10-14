package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseBaselineEngines {
    private LeaseBaselineEngines() {}

    public static LeaseBaselineEngine defaultLeaseBaselineEngine() {
        return new LeaseBaselineEngine(
                new ArrayList<>(List.of(
                        new PercentLeaseBaselineAdjuster(20.2),
                        new TieredLeaseBaselineAdjuster(
                                new ArrayList<>(List.of(1995.0, 3970.0)),
                                new ArrayList<>(List.of(1.08, 0.84))),
                        new RoundingLeaseBaselineAdjuster(0.25),
                        new MinimumLeaseBaselineAdjuster(18.8),
                        new CountryLeaseBaselineAdjuster(new HashMap<>(Map.of("north", 1.31, "online", 1.06, "south", 0.88))))),
                new ArrayList<>(),
                3.5,
                27459.4);
    }
}
