package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachSlotStores {
    private LimitBreachSlotStores() {}

    public static LimitBreachSlotStore newMemoryLimitBreachSlotStore() {
        return new MemoryLimitBreachSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachSlotStore newCachedLimitBreachSlotStore(LimitBreachSlotStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachSlotStore(inner, Caches.<LimitBreachSlot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LimitBreachSlot> findLimitBreachSlots(LimitBreachSlotStore store, LimitBreachSlotQuery query) {
        return query.apply(store.list());
    }
}
