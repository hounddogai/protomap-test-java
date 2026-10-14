package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PoolGroupEngines {
    private PoolGroupEngines() {}

    public static PoolGroupEngine defaultPoolGroupEngine() {
        return new PoolGroupEngine(
                new ArrayList<>(List.of(
                        new PercentPoolGroupAdjuster(3.3),
                        new TieredPoolGroupAdjuster(
                                new ArrayList<>(List.of(2337.0, 6036.0, 6678.0)),
                                new ArrayList<>(List.of(1.0, 0.8, 0.81))),
                        new PoolGroupExposureOffsetAdjuster(0.96),
                        new CapPoolGroupAdjuster(49995.0))),
                new ArrayList<>(),
                2.7,
                23444.7);
    }
}
