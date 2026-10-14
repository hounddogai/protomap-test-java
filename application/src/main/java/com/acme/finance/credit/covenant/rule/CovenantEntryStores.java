package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantEntryStores {
    private CovenantEntryStores() {}

    public static CovenantEntryStore newMemoryCovenantEntryStore() {
        return new MemoryCovenantEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantEntryStore newCachedCovenantEntryStore(CovenantEntryStore inner, int ttl, Clock clock) {
        return new CachedCovenantEntryStore(inner, Caches.<CovenantEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantEntry> findCovenantEntries(CovenantEntryStore store, CovenantEntryQuery query) {
        return query.apply(store.list());
    }
}
