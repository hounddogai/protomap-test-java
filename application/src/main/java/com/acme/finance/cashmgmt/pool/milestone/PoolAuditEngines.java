package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PoolAuditEngines {
    private PoolAuditEngines() {}

    public static PoolAuditEngine defaultPoolAuditEngine() {
        return new PoolAuditEngine(
                new ArrayList<>(List.of(
                        new TieredPoolAuditAdjuster(
                                new ArrayList<>(List.of(5631.0, 6883.0)),
                                new ArrayList<>(List.of(1.03, 0.82))),
                        new PoolAuditFxRateOffsetAdjuster(1.47),
                        new PercentPoolAuditAdjuster(13.5),
                        new MinimumPoolAuditAdjuster(34.5),
                        new CapPoolAuditAdjuster(37524.0))),
                new ArrayList<>(),
                4.7,
                8496.5);
    }
}
