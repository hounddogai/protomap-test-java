package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastSlotStores {
    private ForecastSlotStores() {}

    public static ForecastSlotStore newMemoryForecastSlotStore() {
        return new MemoryForecastSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastSlotStore newCachedForecastSlotStore(ForecastSlotStore inner, int ttl, Clock clock) {
        return new CachedForecastSlotStore(inner, Caches.<ForecastSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastSlot> findForecastSlots(ForecastSlotStore store, ForecastSlotQuery query) {
        return query.apply(store.list());
    }
}
