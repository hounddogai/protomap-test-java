package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PoolMappingEngines {
    private PoolMappingEngines() {}

    public static PoolMappingEngine defaultPoolMappingEngine() {
        return new PoolMappingEngine(
                new ArrayList<>(List.of(
                        new PoolMappingDurationMinutesOffsetAdjuster(1.31),
                        new RoundingPoolMappingAdjuster(1.0),
                        new TieredPoolMappingAdjuster(
                                new ArrayList<>(List.of(55.0, 7622.0, 7805.0, 7820.0)),
                                new ArrayList<>(List.of(0.89, 0.97, 0.99, 1.16))),
                        new CapPoolMappingAdjuster(22939.0),
                        new PercentPoolMappingAdjuster(12.0))),
                new ArrayList<>(),
                3.0,
                44430.0);
    }
}
