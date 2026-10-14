package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachEntryStores {
    private LimitBreachEntryStores() {}

    public static LimitBreachEntryStore newMemoryLimitBreachEntryStore() {
        return new MemoryLimitBreachEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachEntryStore newCachedLimitBreachEntryStore(LimitBreachEntryStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachEntryStore(inner, Caches.<LimitBreachEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LimitBreachEntry> findLimitBreachEntries(LimitBreachEntryStore store, LimitBreachEntryQuery query) {
        return query.apply(store.list());
    }
}
