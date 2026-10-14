package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public final class LeaseMilestoneEngines {
    private LeaseMilestoneEngines() {}

    public static LeaseMilestoneEngine defaultLeaseMilestoneEngine() {
        return new LeaseMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumLeaseMilestoneAdjuster(4.3),
                        new TieredLeaseMilestoneAdjuster(
                                new ArrayList<>(List.of(111.0, 7098.0, 8418.0)),
                                new ArrayList<>(List.of(0.97, 0.91, 1.13))),
                        new PercentLeaseMilestoneAdjuster(-11.0))),
                new ArrayList<>(),
                1.5,
                54865.0);
    }
}
