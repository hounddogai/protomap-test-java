package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPoolEntryStores {
    private LegacyPoolEntryStores() {}

    public static LegacyPoolEntryStore newMemoryLegacyPoolEntryStore() {
        return new MemoryLegacyPoolEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPoolEntryStore newCachedLegacyPoolEntryStore(LegacyPoolEntryStore inner, int ttl, Clock clock) {
        return new CachedLegacyPoolEntryStore(inner, Caches.<LegacyPoolEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LegacyPoolEntry> findLegacyPoolEntries(LegacyPoolEntryStore store, LegacyPoolEntryQuery query) {
        return query.apply(store.list());
    }
}
