package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LeaseScheduleEngines {
    private LeaseScheduleEngines() {}

    public static LeaseScheduleEngine defaultLeaseScheduleEngine(Registry flags) {
        return new LeaseScheduleEngine(
                new ArrayList<>(List.of(
                        new CapLeaseScheduleAdjuster(32414.0),
                        new MinimumLeaseScheduleAdjuster(31.9),
                        new RoundingLeaseScheduleAdjuster(0.25),
                        new FlaggedLeaseScheduleAdjuster(flags, "lease-schedule-legacy", 7.6))),
                new ArrayList<>(),
                2.9,
                35384.4);
    }
}
