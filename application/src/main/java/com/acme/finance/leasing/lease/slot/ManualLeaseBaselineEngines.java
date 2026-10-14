package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseBaselineEngines {
    private ManualLeaseBaselineEngines() {}

    public static ManualLeaseBaselineEngine defaultManualLeaseBaselineEngine() {
        return new ManualLeaseBaselineEngine(
                new ArrayList<>(List.of(
                        new PercentManualLeaseBaselineAdjuster(15.3),
                        new MinimumManualLeaseBaselineAdjuster(34.2),
                        new RoundingManualLeaseBaselineAdjuster(1.0),
                        new CapManualLeaseBaselineAdjuster(9389.0))),
                new ArrayList<>(),
                0.5,
                52544.9);
    }
}
