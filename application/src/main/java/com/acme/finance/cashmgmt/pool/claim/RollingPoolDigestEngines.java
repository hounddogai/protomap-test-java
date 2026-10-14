package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public final class RollingPoolDigestEngines {
    private RollingPoolDigestEngines() {}

    public static RollingPoolDigestEngine defaultRollingPoolDigestEngine() {
        return new RollingPoolDigestEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingPoolDigestAdjuster(0.5),
                        new CapRollingPoolDigestAdjuster(32904.0),
                        new TieredRollingPoolDigestAdjuster(
                                new ArrayList<>(List.of(3137.0, 3736.0, 6446.0)),
                                new ArrayList<>(List.of(0.92, 0.88, 1.14))),
                        new MinimumRollingPoolDigestAdjuster(21.6))),
                new ArrayList<>(),
                4.8,
                53714.2);
    }
}
