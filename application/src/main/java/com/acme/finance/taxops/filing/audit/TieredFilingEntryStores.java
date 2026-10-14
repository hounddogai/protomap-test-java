package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredFilingEntryStores {
    private TieredFilingEntryStores() {}

    public static TieredFilingEntryStore newMemoryTieredFilingEntryStore() {
        return new MemoryTieredFilingEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredFilingEntryStore newCachedTieredFilingEntryStore(TieredFilingEntryStore inner, int ttl, Clock clock) {
        return new CachedTieredFilingEntryStore(inner, Caches.<TieredFilingEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TieredFilingEntry> findTieredFilingEntries(TieredFilingEntryStore store, TieredFilingEntryQuery query) {
        return query.apply(store.list());
    }
}
