package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityReservationStores {
    private LiquidityReservationStores() {}

    public static LiquidityReservationStore newMemoryLiquidityReservationStore() {
        return new MemoryLiquidityReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityReservationStore newCachedLiquidityReservationStore(LiquidityReservationStore inner, int ttl, Clock clock) {
        return new CachedLiquidityReservationStore(
                inner,
                Caches.<LiquidityReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LiquidityReservation> findLiquidityReservations(LiquidityReservationStore store, LiquidityReservationQuery query) {
        return query.apply(store.list());
    }
}
