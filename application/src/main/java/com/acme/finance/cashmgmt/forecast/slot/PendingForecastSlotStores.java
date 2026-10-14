package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingForecastSlotStores {
    private PendingForecastSlotStores() {}

    public static PendingForecastSlotStore newMemoryPendingForecastSlotStore() {
        return new MemoryPendingForecastSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingForecastSlotStore newCachedPendingForecastSlotStore(PendingForecastSlotStore inner, int ttl, Clock clock) {
        return new CachedPendingForecastSlotStore(
                inner,
                Caches.<PendingForecastSlot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingForecastSlot> findPendingForecastSlots(PendingForecastSlotStore store, PendingForecastSlotQuery query) {
        return query.apply(store.list());
    }
}
