package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolReservationEngines {
    private PoolReservationEngines() {}

    public static PoolReservationEngine defaultPoolReservationEngine() {
        return new PoolReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingPoolReservationAdjuster(0.1),
                        new PercentPoolReservationAdjuster(-9.8),
                        new TieredPoolReservationAdjuster(
                                new ArrayList<>(List.of(1662.0, 4345.0, 5312.0)),
                                new ArrayList<>(List.of(1.01, 0.97, 0.94))),
                        new NamePoolReservationAdjuster(new HashMap<>(Map.of("west", 1.3, "retail", 1.09))),
                        new PoolReservationRateOffsetAdjuster(1.71))),
                new ArrayList<>(),
                2.2,
                66231.8);
    }
}
