package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedLiquidityReservationStores {
    private BatchedLiquidityReservationStores() {}

    public static BatchedLiquidityReservationStore newMemoryBatchedLiquidityReservationStore() {
        return new MemoryBatchedLiquidityReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedLiquidityReservationStore newCachedBatchedLiquidityReservationStore(BatchedLiquidityReservationStore inner, int ttl, Clock clock) {
        return new CachedBatchedLiquidityReservationStore(
                inner,
                Caches.<BatchedLiquidityReservation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedLiquidityReservation> findBatchedLiquidityReservations(BatchedLiquidityReservationStore store, BatchedLiquidityReservationQuery query) {
        return query.apply(store.list());
    }
}
