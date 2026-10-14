package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolSlotStores {
    private PoolSlotStores() {}

    public static PoolSlotStore newMemoryPoolSlotStore() {
        return new MemoryPoolSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolSlotStore newCachedPoolSlotStore(PoolSlotStore inner, int ttl, Clock clock) {
        return new CachedPoolSlotStore(inner, Caches.<PoolSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolSlot> findPoolSlots(PoolSlotStore store, PoolSlotQuery query) {
        return query.apply(store.list());
    }
}
