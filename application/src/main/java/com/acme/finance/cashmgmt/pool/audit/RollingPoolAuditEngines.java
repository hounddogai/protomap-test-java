package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public final class RollingPoolAuditEngines {
    private RollingPoolAuditEngines() {}

    public static RollingPoolAuditEngine defaultRollingPoolAuditEngine() {
        return new RollingPoolAuditEngine(
                new ArrayList<>(List.of(
                        new CapRollingPoolAuditAdjuster(37423.0),
                        new MinimumRollingPoolAuditAdjuster(23.3),
                        new PercentRollingPoolAuditAdjuster(14.6))),
                new ArrayList<>(),
                3.2,
                18318.8);
    }
}
