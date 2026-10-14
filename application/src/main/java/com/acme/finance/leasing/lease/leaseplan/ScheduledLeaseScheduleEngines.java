package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledLeaseScheduleEngines {
    private ScheduledLeaseScheduleEngines() {}

    public static ScheduledLeaseScheduleEngine defaultScheduledLeaseScheduleEngine(Registry flags) {
        return new ScheduledLeaseScheduleEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledLeaseScheduleAdjuster(5.0),
                        new FlaggedScheduledLeaseScheduleAdjuster(flags, "scheduled-lease-schedule-primary", 9.3),
                        new ScheduledLeaseScheduleWeightOffsetAdjuster(0.57),
                        new PercentScheduledLeaseScheduleAdjuster(-12.5),
                        new TieredScheduledLeaseScheduleAdjuster(
                                new ArrayList<>(List.of(903.0, 3809.0, 9388.0)),
                                new ArrayList<>(List.of(0.98, 1.11, 1.06))))),
                new ArrayList<>(),
                3.7,
                31753.1);
    }
}
