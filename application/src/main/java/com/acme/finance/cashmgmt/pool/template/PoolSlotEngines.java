package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolSlotEngines {
    private PoolSlotEngines() {}

    public static PoolSlotEngine defaultPoolSlotEngine() {
        return new PoolSlotEngine(
                new ArrayList<>(List.of(
                        new PoolSlotRateOffsetAdjuster(1.21),
                        new MinimumPoolSlotAdjuster(30.6),
                        new RoundingPoolSlotAdjuster(1.0),
                        new SegmentPoolSlotAdjuster(new HashMap<>(Map.of("west", 0.8, "online", 1.07))),
                        new TieredPoolSlotAdjuster(
                                new ArrayList<>(List.of(6623.0, 9075.0)),
                                new ArrayList<>(List.of(0.82, 1.11))),
                        new PercentPoolSlotAdjuster(-8.9))),
                new ArrayList<>(),
                0.1,
                39812.5);
    }
}
