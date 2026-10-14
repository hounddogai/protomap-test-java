package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolReservationStores {
    private PoolReservationStores() {}

    public static PoolReservationStore newMemoryPoolReservationStore() {
        return new MemoryPoolReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolReservationStore newCachedPoolReservationStore(PoolReservationStore inner, int ttl, Clock clock) {
        return new CachedPoolReservationStore(inner, Caches.<PoolReservation>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolReservation> findPoolReservations(PoolReservationStore store, PoolReservationQuery query) {
        return query.apply(store.list());
    }
}
