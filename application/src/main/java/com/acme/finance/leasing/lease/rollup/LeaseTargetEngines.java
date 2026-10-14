package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LeaseTargetEngines {
    private LeaseTargetEngines() {}

    public static LeaseTargetEngine defaultLeaseTargetEngine(Registry flags) {
        return new LeaseTargetEngine(
                new ArrayList<>(List.of(
                        new PercentLeaseTargetAdjuster(17.6),
                        new MinimumLeaseTargetAdjuster(4.7),
                        new LeaseTargetDiscountOffsetAdjuster(0.66),
                        new FlaggedLeaseTargetAdjuster(flags, "lease-target-lenient", 8.6))),
                new ArrayList<>(),
                3.9,
                10417.4);
    }
}
