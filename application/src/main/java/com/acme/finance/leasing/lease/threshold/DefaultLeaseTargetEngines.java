package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultLeaseTargetEngines {
    private DefaultLeaseTargetEngines() {}

    public static DefaultLeaseTargetEngine defaultDefaultLeaseTargetEngine(Registry flags) {
        return new DefaultLeaseTargetEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultLeaseTargetAdjuster(24.2),
                        new FlaggedDefaultLeaseTargetAdjuster(flags, "default-lease-target-global", -8.6),
                        new CapDefaultLeaseTargetAdjuster(5281.0),
                        new RoundingDefaultLeaseTargetAdjuster(0.1))),
                new ArrayList<>(),
                4.8,
                93093.4);
    }
}
