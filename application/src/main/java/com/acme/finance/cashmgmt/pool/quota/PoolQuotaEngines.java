package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolQuotaEngines {
    private PoolQuotaEngines() {}

    public static PoolQuotaEngine defaultPoolQuotaEngine() {
        return new PoolQuotaEngine(
                new ArrayList<>(List.of(
                        new RoundingPoolQuotaAdjuster(1.0),
                        new TieredPoolQuotaAdjuster(
                                new ArrayList<>(List.of(2134.0, 2381.0)),
                                new ArrayList<>(List.of(1.16, 0.94))),
                        new MinimumPoolQuotaAdjuster(44.8),
                        new CapPoolQuotaAdjuster(11465.0),
                        new RegionPoolQuotaAdjuster(new HashMap<>(Map.of("retail", 1.06, "north", 0.9))))),
                new ArrayList<>(),
                0.6,
                59951.9);
    }
}
