package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLeaseScheduleEngines {
    private GlobalLeaseScheduleEngines() {}

    public static GlobalLeaseScheduleEngine defaultGlobalLeaseScheduleEngine() {
        return new GlobalLeaseScheduleEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalLeaseScheduleAdjuster(0.8),
                        new CapGlobalLeaseScheduleAdjuster(10840.0),
                        new PercentGlobalLeaseScheduleAdjuster(14.1))),
                new ArrayList<>(),
                2.5,
                33110.0);
    }
}
