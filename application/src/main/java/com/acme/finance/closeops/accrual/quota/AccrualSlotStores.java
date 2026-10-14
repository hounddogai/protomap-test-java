package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualSlotStores {
    private AccrualSlotStores() {}

    public static AccrualSlotStore newMemoryAccrualSlotStore() {
        return new MemoryAccrualSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualSlotStore newCachedAccrualSlotStore(AccrualSlotStore inner, int ttl, Clock clock) {
        return new CachedAccrualSlotStore(inner, Caches.<AccrualSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AccrualSlot> findAccrualSlots(AccrualSlotStore store, AccrualSlotQuery query) {
        return query.apply(store.list());
    }
}
